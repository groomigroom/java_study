타임리프(Thymeleaf)에서 특정 값이 model에 존재할 때만 <a> 태그에 href 속성을 적용하려면 엘비스 연산자(?:)를 사용하는 것이 가장 깔끔하고 권장되는 방법입니다.

1. 엘비스 연산자 (?:) 사용 (가장 추천)

삼항 연산자를 축약한 형태로, 조건이 참일 때만 URL을 생성하고 거짓일 때는 null을 반환합니다. 타임리프는 속성 값이 null이면 해당 HTML 속성(href) 자체를 렌더링하지 않습니다.
html
<!-- model의 'targetUrl'이 null이 아니고 빈 문자열이 아닐 때만 href 생성 -->
<a th:href="${not #strings.isEmpty(targetUrl)} ? @{${targetUrl}}">링크 텍스트</a>

<!-- 특정 조건(예: isActive가 true일 때)에만 고정된 경로로 href 생성 -->
<a th:href="${isActive} ? @{/board/detail(id=${item.id})}">상세보기</a>
코드를 사용할 때는 주의가 필요합니다.
• 장점: 조건이 거짓이면 <a> 태그만 남고 href 속성이 완전히 사라지므로, 클릭해도 페이지가 이동하거나 새로고침되지 않습니다.
• 주의: @{...} 내부에 직접 조건문을 넣는 것이 아니라, @{...} 바깥에서 조건을 판별해야 합니다.

2. 기본 삼항 연산자 (? :) 사용

거짓일 때 href="#"이나 자바스크립트 무효화(javascript:void(0);) 등을 명시적으로 넣고 싶을 때 사용합니다.
html
<a th:href="${targetUrl != null} ? @{${targetUrl}} : '#'">링크 텍스트</a>
코드를 사용할 때는 주의가 필요합니다.
• 단점: 거짓일 때 클릭하면 화면 최상단으로 스크롤이 올라가는 등 원치 않는 동작이 발생할 수 있습니다.

3. th:block과 th:if / th:unless 분리

링크가 있을 때와 없을 때 태그 구조나 CSS 클래스가 아예 달라져야 한다면 태그를 분리하는 것이 좋습니다.
html
<!-- 값이 있을 때: a 태그 렌더링 -->
<a th:if="${targetUrl != null}" th:href="@{${targetUrl}}" class="active-link">상세보기</a>

<!-- 값이 없을 때: span 태그로 대체 -->
<span th:unless="${targetUrl != null}" class="disabled-text">상세보기</span>
코드를 사용할 때는 주의가 필요합니다.
혹시 model에 담겨 오는 데이터의 타입(단순 URL 문자열, 객체, Boolean 플래그 등)이나 링크가 없을 때의 UI 처리 방식(비활성화 스타일 적용, 태그 변경 등)을 알려주시면 상황에 딱 맞는 코드로 수정해 드릴 수 있습니다.
