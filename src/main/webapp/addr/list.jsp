<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	.table{
		display:table;
	}
	.row{
		display:table-row;
	}
	.col{
		display:table-cell;;
		border:1px solid black;
		padding:0.5rem;
	}
</style>
</head>
<body>
	<form id="sfrm" action="list.ad">
		<select name="field" id="field">
			<option value="name">이름</option>
			<option value="tel">전화번호</option>
		</select>
		<input type="text" name="word" id="word" value="">
		<input type="submit" value="검색"  id="searchBtn"/>
	</form>
	<div class="table">
		<div class="row">
			<div class="col">num</div> 
			<div class="col">name</div>
			<div class="col">addr</div>
			<div class="col">tel</div>
			<div class="col">zipcode</div>
		</div>	
		<c:forEach items="${arr }" var="address" >
			<div class="row">
				<div class="col">${address.num }</div> 
				<div class="col"><a href="view.ad?num=${address.num}">${address.name }</a></div>
				<div class="col">${address.addr }</div>
				<div class="col">${address.tel }</div>
				<div class="col">${address.zipcode }</div>
			</div>
		</c:forEach>
	</div>
</body>
</html>