<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>찾아 오시는 길</title>
</head>
<body>
	<jsp:include page="/WEB-INF/jsp/header-link/include/header.jsp" />
	<h2>찾아 오시는 길</h2>
	<%-- 카카오지도 넣기 --%>
</body>
</html>


<%-- ----------------------------------header.jsp---------------------------------- --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<header>
	<h1><a href="<c:url value='/EgovContent.do'/>">전남광주통합특별시 데이터 센터</a></h1>
	<nav>
		<ul>
			<li>메뉴1
				<ul>
					<li>
						<a href="<c:url value='/menu-one-greeting.do'/>">인사말</a>
					</li>
					<li>
						<a href="<c:url value='/menu-one-history.do'/>">연혁</a>
					</li>
					<li>
						<a href="<c:url value='/menu-one-organization-chart.do'/>">조직도</a>
					</li>
					<li>
						<a href="<c:url value='/menu-one-find-road.do'/>">찾아오시는 길</a>
					</li>
							
				</ul>
			</li>
			<li>주요 사업
				<ul>
					<li>
						<a href="<c:url value='/menu2/data-security.do'/>">데이터 보안 관리 서비스</a>
					</li>
					<li>
						<a href="<c:url value='/menu2/ai-data-center.do'/>">AI 연산 전용 데이터 센터</a>
					</li>
					<li>
						<a href="<c:url value='/menu2/data-backup-service.do'/>">데이터 백업 및 복구 서비스</a>
					</li>
					<li>
						<a href="<c:url value='/menu2/cloud-data-center-borrow.do'/>">클라우드 데이터 센터 임대</a>
					</li>
							
				</ul>
			</li>
		</ul>
	</nav>
</header>
