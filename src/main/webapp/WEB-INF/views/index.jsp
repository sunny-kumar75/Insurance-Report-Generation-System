<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insurance Report Generation</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background-color: #f5f0df;
            font-family: Arial, sans-serif;
        }

        .main-container {
            margin-top: 35px;
            margin-bottom: 40px;
        }

        .header {
            background-color: #285c3b;
            color: white;
            padding: 20px;
            text-align: center;
            border-radius: 8px;
            margin-bottom: 25px;
        }

        .card {
            background-color: #fffdf5;
            border: none;
            border-radius: 10px;
            margin-bottom: 25px;
        }

        .card-header {
            background-color: #285c3b;
            color: white;
            font-size: 20px;
            font-weight: bold;
        }

        .form-label {
            font-weight: bold;
            color: #285c3b;
        }

        .btn-search {
            background-color: #285c3b;
            color: white;
        }

        .btn-search:hover {
            background-color: #19442a;
            color: white;
        }

        .btn-reset {
            background-color: #e8dfc5;
            color: #333;
        }

        .table thead th {
            background-color: #285c3b;
            color: white;
            padding: 20px;
            font-size: 18px;
            white-space: nowrap;
        }

        .table tbody td {
            padding: 12px;
            vertical-align: middle;
        }

        .table-container {
            overflow-x: auto;
        }
    </style>
</head>

<body>

<div class="container-fluid main-container">

    <!-- Page Header -->
    <div class="header">
        <h2>Insurance Report Generation</h2>
    </div>

    <!-- Search Form -->
    <div class="card shadow">

        <div class="card-header">
            Search Citizen Plans
        </div>

        <div class="card-body">

            <form:form action="${pageContext.request.contextPath}/search"
                       method="POST"
                       modelAttribute="search">

                <div class="row g-3">

                    <!-- Plan Name -->
                    <div class="col-md-4">
                        <label class="form-label">Plan Name</label>

                        <form:select path="planName" cssClass="form-select">
                            <form:option value="">-- Select Plan --</form:option>
                            <form:options items="${names}"/>
                        </form:select>
                    </div>

                    <!-- Plan Status -->
                    <div class="col-md-4">
                        <label class="form-label">Plan Status</label>

                        <form:select path="planeStatus" cssClass="form-select">
                            <form:option value="">-- Select Status --</form:option>
                            <form:options items="${status}"/>
                        </form:select>
                    </div>

                    <!-- Gender -->
                    <div class="col-md-4">
                        <label class="form-label">Gender</label>

                        <form:select path="gender" cssClass="form-select">
                            <form:option value="">-- Select Gender --</form:option>
                            <form:option value="Male">Male</form:option>
                            <form:option value="Female">Female</form:option>
                        </form:select>
                    </div>

                    <!-- Start Date -->
                    <div class="col-md-4">
                        <label class="form-label">Start Date</label>

                        <form:input path="startDate"
                                    type="date"
                                    cssClass="form-control"/>
                    </div>

                    <!-- End Date -->
                    <div class="col-md-4">
                        <label class="form-label">End Date</label>

                        <form:input path="endDate"
                                    type="date"
                                    cssClass="form-control"/>
                    </div>

                </div>

                <!-- Buttons -->
                <div class="mt-4 text-center">

                    <button type="submit" class="btn btn-search px-4">
                        Search
                    </button>

                    <a href="${pageContext.request.contextPath}/"
                       class="btn btn-reset px-4">
                        Reset
                    </a>

                </div>

            </form:form>

        </div>
    </div>

    <!-- Search Results -->
    <div class="card shadow">

        <div class="card-header">
            Citizen Plan Details
        </div>

        <div class="card-body">

            <!-- Export Buttons -->
            <div class="mb-3 text-end">

                <a href="${pageContext.request.contextPath}/excel"
                   class="btn btn-success">
                    Export Excel
                </a>

                <a href="${pageContext.request.contextPath}/pdf"
                   class="btn btn-danger">
                    Export PDF
                </a>

            </div>

            <!-- Table -->
            <div class="table-container">

                <table class="table table-bordered table-striped text-center">

                    <thead>
                        <tr>
                            <th>Citizen ID</th>
                            <th>Citizen Name</th>
                            <th>Gender</th>
                            <th>Plan Name</th>
                            <th>Plan Status</th>
                            <th>Benefit Amount</th>
                            <th>Start Date</th>
                            <th>End Date</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach items="${plans}" var="plan">

                            <tr>
                                <td>${plan.citizenId}</td>
                                <td>${plan.citizenName}</td>
                                <td>${plan.gender}</td>
                                <td>${plan.planName}</td>
                                <td>${plan.planStatus}</td>
                                <td>₹ ${plan.benefitAmount}</td>
                                <td>${plan.planStartDate}</td>
                                <td>${plan.planEndDate}</td>
                            </tr>

                        </c:forEach>

                        <c:if test="${empty plans}">
                            <tr>
                                <td colspan="8" class="text-center">
                                    No Records Found
                                </td>
                            </tr>
                        </c:if>

                    </tbody>

                </table>

            </div>

        </div>
    </div>

</div>

</body>
</html>
