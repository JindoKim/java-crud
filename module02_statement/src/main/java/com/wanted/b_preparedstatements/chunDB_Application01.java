package com.wanted.b_preparedstatements;

import com.wanted.common.tb_classDTO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InvalidPropertiesFormatException;
import java.util.Properties;
import java.util.Scanner;

import static com.wanted.common.JDBCTemplate.close;
import static com.wanted.common.JDBCTemplate.getConnection;

public class chunDB_Application01 {
    public static void main(String[] args) {
        /* comment.
         *  SQL 구문은 1문장으로 끝나면 문자열로 작성해도 큰 무리가 없다.
         *  다만, Join을 하거나, 조건이 복잡해진다면 문자열 합치기로
         *  SQL 구문을 작성하기 굉장히 어려워진다.
         */

        Connection con = getConnection();

        PreparedStatement stmt = null;
        ResultSet rset = null;

        // 1명의 모든 정보를 담을 수 있는 EmployeeDTO 객체 생성
        tb_classDTO emp = null;




        Properties prop = new Properties();
        try {

            prop.loadFromXML(new FileInputStream("src/main/java/com/wanted/b_preparedstatements/employee-query.xml"));
            //statement 는 Connection 을 통해 객체 생성
            String query = prop.getProperty("chun01");
            stmt = con.prepareStatement(query);
            rset = stmt.executeQuery();
            while(rset.next()) {
                emp = new tb_classDTO(rset.getString("DEPARTMENT_NAME"));
                emp.setCATEGORY(rset.getString("CATEGORY"));

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (InvalidPropertiesFormatException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            close(stmt);
            close(con);
            close(rset);
        }

        System.out.println("조회 한 사원의 정보 : " + emp);
    }
}
