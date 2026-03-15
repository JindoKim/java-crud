package com.wanted.b_preparedstatements;

import java.sql.*;
import java.util.Scanner;

import static com.wanted.common.JDBCTemplate.close;
import static com.wanted.common.JDBCTemplate.getConnection;

public class Application02 {
    public static void main(String[] args) {
        Connection con = getConnection();
        /* comment.
         *   Jdbc 의 핵심적인 인터페이스 2가지.
         *   1. Statement
         *   SQL은 저장하고 실행할 수 있는 기능을 가진 인터페이스
         *   2. ResultSet
         *   - SQL 문 결과 집합을 받아올 수 있는 인터페이스
         */


        PreparedStatement pstmt = null;
        ResultSet rset = null;



        try {
            //statement 는 Connection 을 통해 객체 생성

            Scanner sc = new Scanner(System.in);
            System.out.println("조회하실 사번을 입력해주십쇼!! (1):");
            String empId = sc.nextLine();
            System.out.println("조회하실 사번을 입력해주십쇼!! (2):");
            String empId2 = sc.nextLine();

            pstmt = con.prepareStatement("SELECT EMP_ID, EMP_NAME FROM EMPLOYEE WHERE EMP_ID = ? or EMP_ID = ?");
            /*
            * ? : placeholder
            *   ? 갯수에 따라 parameterIndex 가 결정된다.
            *   ? 항상 set 메소드로 값을 채워줘야 한다.
            *
            * */
            pstmt.setString(1, empId);
            pstmt.setString(2, empId2);
            rset = pstmt.executeQuery();
            while(rset.next()) {
                /* comment. next() : ResultSet 을 목록화 시켜
                 *   행이 존재하면 True, 존재하지 않으면 False 를 반환한다.
                 * */
                System.out.println(rset.getString("EMP_ID") + "번" + rset.getString("EMP_NAME") + "사원");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            close(pstmt);
            close(con);
            close(rset);
        }
    }
}
