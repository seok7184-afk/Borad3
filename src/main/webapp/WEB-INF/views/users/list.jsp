<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="/css/common.css" rel="stylesheet"/>
<style>
   table{width : 100%}
   td{
      padding : 5px;
      text-align: center;
      font_size: 14px;
      border : 1px solid #B9E0FD;
      }
   tr:first-child{
      background-color: #B9E0FD;
      color:white;
      td {
         border : 1px solid white;
         }
      }
   tr:nth-of-type(2) td {
      text-align: right;
      padding-right: 10px;
      }
</style>
</head>
<body>
	<main>
	  <h2>회원 목록</h2>
	  <table>
	    <tr>
	      <td>회원 아이디</td>
	      <td>회원 이름</td>
	      <td>이메일</td>
	      <td>UPOINT</td>
	      <td>날짜</td>
	      <td>삭제</td>
	      <td>수정</td>
	    </tr>
	    <tr>
	      <td colspan="7">
	        [<a href="/User/WriteForm">회원 등록</a>]&nbsp;&nbsp;
	        [<a href="/">회원 등록2</a>]&nbsp;&nbsp;
	        [<a href="/">Home</a>]
	      </td>
	    </tr>
	    <c:forEach var="user" items="${userList}">
	      <tr>
	        <td>${user.userid}</td>
		    <td>${user.username}</td>
		    <td>${user.email}</td>
		    <td>${user.upoint}</td>
		    <td>${user.regdate}</td>
	        <td><a href="/User/Delete?userid=${user.userid}">삭제</a></td>
	        <td><a href="/User/UpdateForm?userid=${user.userid}">수정</a></td>
	      </tr>
	    </c:forEach>
	  </table>
	</main>
</body>
</html>