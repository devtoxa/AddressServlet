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
	<form method="post" action="update.ad">
		<div class="table">
			<div class="row">
					<div class="col">num</div> 
					<div class="col">name</div>
					<div class="col">addr</div>
					<div class="col">tel</div>
					<div class="col">zipcode</div>
			</div>
			<div class="row">
				<div class="col"><input type="text" name="num" readonly="readonly" value="${address.num }"/></div> 
				<div class="col"><input type="text" name="name" value="${address.name }"></div>
				<div class="col"><input type="text" name="addr" value="${address.addr }"></div>
				<div class="col"><input type="text" name="tel" value="${address.tel }"></div>
				<div class="col"><input type="text" name="zipcode" value="${address.zipcode }"></div>
			</div>
		</div>
		<input type="submit" value="수정">
	</form>
	<hr>
	<form method="post" action="del.ad?num=${address.num}">
		<input type="submit" value="삭제" >
	</form>
	<form method="get" action="list.ad">
		<input type="submit" value="전체보기" >
	</form>
</body>
</html>