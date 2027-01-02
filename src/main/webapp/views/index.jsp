<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Citizen Search Portal</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
          rel="stylesheet">

    <style>
        body {
            background: #f1f5f9;
            font-family: 'Segoe UI', sans-serif;
        }

        .header {
            background: linear-gradient(135deg, #0d6efd, #6610f2);
            color: white;
            padding: 35px 20px;
            border-radius: 0 0 25px 25px;
            margin-bottom: 35px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.12);
        }

        .header h2 {
            font-weight: 700;
        }

        .main-card {
            border: none;
            border-radius: 16px;
            box-shadow: 0 5px 25px rgba(0,0,0,0.07);
        }

        .card-header-custom {
            background: white;
            border-bottom: 1px solid #eee;
            padding: 20px;
            border-radius: 16px 16px 0 0 !important;
        }

        .form-label {
            font-weight: 600;
            color: #344054;
        }

        .form-select, .form-control {
            border-radius: 9px;
            padding: 11px;
            border: 1px solid #d0d5dd;
        }

        .form-select:focus, .form-control:focus {
            border-color: #0d6efd;
            box-shadow: 0 0 0 3px rgba(13,110,253,0.12);
        }

        .btn-search {
            background: linear-gradient(135deg, #0d6efd, #6610f2);
            color: white;
            border: none;
            padding: 11px 30px;
            border-radius: 9px;
            font-weight: 600;
        }

        .btn-search:hover {
            color: white;
            opacity: 0.9;
        }

        .btn-reset {
            padding: 11px 25px;
            border-radius: 9px;
        }

        .results-card {
            border: none;
            border-radius: 16px;
            box-shadow: 0 5px 25px rgba(0,0,0,0.07);
        }

        .table thead th {
            background: #eaf1ff;
            color: #344054;
            white-space: nowrap;
            font-size: 13px;
            padding: 15px;
        }

        .table tbody td {
            padding: 13px;
            vertical-align: middle;
            white-space: nowrap;
            font-size: 14px;
        }

        .table tbody tr:hover {
            background: #f5f8ff;
        }

        .section-title {
            font-weight: 700;
            color: #1e293b;
        }

        .empty-box {
            padding: 45px 15px;
            text-align: center;
            color: #64748b;
        }

        .empty-box i {
            font-size: 45px;
            color: #94a3b8;
        }

        .badge {
            padding: 7px 12px;
            border-radius: 20px;
        }
    </style>
</head>

<body>

<!-- HEADER -->
<div class="header text-center">
    <h2>
        <i class="bi bi-people-fill"></i>
        Citizen Management Portal
    </h2>
    <p class="mb-0 mt-2">
        Search, filter and manage citizen benefit records
    </p>
</div>

<div class="container-fluid px-lg-5">

    <!-- SEARCH FORM -->
    <div class="card main-card mb-4">

        <div class="card-header-custom">
            <h5 class="section-title mb-0">
                <i class="bi bi-search text-primary"></i>
                Citizen Search
            </h5>
            <small class="text-muted">
                Apply filters to find citizen records
            </small>
        </div>

        <div class="card-body p-4">

            <form action="${pageContext.request.contextPath}/search"
                  method="get">

                <div class="row g-4">

                    <!-- PLAN NAME -->
                    <div class="col-md-6 col-lg-4">
                        <label class="form-label">
                            <i class="bi bi-card-list"></i> Plan Name
                        </label>

                        <select name="planName" class="form-select">
                            <option value="">-- Select Plan --</option>

                            <c:forEach items="${planNames}" var="plan">
                                <option value="${plan}"
                                    ${searchRequest.planName == plan ? 'selected' : ''}>
                                        ${plan}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- PLAN STATUS -->
                    <div class="col-md-6 col-lg-4">
                        <label class="form-label">
                            <i class="bi bi-check-circle"></i> Plan Status
                        </label>

                        <select name="planStatus" class="form-select">
                            <option value="">-- Select Status --</option>

                            <c:forEach items="${planStatuses}" var="status">
                                <option value="${status}"
                                    ${searchRequest.planStatus == status ? 'selected' : ''}>
                                        ${status}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- GENDER -->
                    <div class="col-md-6 col-lg-4">
                        <label class="form-label">
                            <i class="bi bi-person"></i> Gender
                        </label>

                        <select name="gender" class="form-select">
                            <option value="">-- Select Gender --</option>

                            <option value="Male"
                            ${searchRequest.gender == 'Male' ? 'selected' : ''}>
                                Male
                            </option>

                            <option value="Female"
                            ${searchRequest.gender == 'Female' ? 'selected' : ''}>
                                Female
                            </option>

                            <option value="Other"
                            ${searchRequest.gender == 'Other' ? 'selected' : ''}>
                                Other
                            </option>
                        </select>
                    </div>

                    <!-- START DATE -->
                    <div class="col-md-6 col-lg-4">
                        <label class="form-label">
                            <i class="bi bi-calendar-event"></i> Start Date
                        </label>

                        <input type="date"
                               name="startDate"

                               class="form-control"
                               value="${searchRequest.startDate}">
                    </div>

                    <!-- END DATE -->
                    <div class="col-md-6 col-lg-4">
                        <label class="form-label">
                            <i class="bi bi-calendar-check"></i> End Date
                        </label>

                        <input type="date"
                               name="endDate"
                               class="form-control"

                               value="${searchRequest.endDate}">
                    </div>

                </div>
<%--                No--%>
                <c:if test="${not empty msg}">
                    <h3 style="color:red; text-align:center;">
                            ${msg}
                    </h3>


                </c:if>                <!-- BUTTONS -->
                <div class="mt-4 d-flex gap-2">

                    <button type="submit" class="btn btn-search">
                        <i class="bi bi-search"></i> Search
                    </button>

                    <a href="${pageContext.request.contextPath}/"
                       class="btn btn-outline-secondary btn-reset">
                        <i class="bi bi-arrow-counterclockwise"></i> Reset
                    </a>

                </div>

            </form>
        </div>
    </div>


    <!-- SEARCH RESULTS -->
    <div class="card results-card mb-5">

        <div class="card-header-custom d-flex justify-content-between align-items-center">

            <h5 class="section-title mb-0">
                <i class="bi bi-table text-primary"></i>
                Citizen Search Results
            </h5>

            <span class="badge bg-primary">
                <i class="bi bi-people"></i> Records
            </span>

        </div>

        <div class="card-body p-0">

            <c:if test="${not empty citizens}">

                <div class="table-responsive">

                    <table class="table table-hover table-bordered mb-0">

                        <thead>
                        <tr>
                            <th>Citizen ID</th>
                            <th>Citizen Name</th>
                            <th>Plan Name</th>
                            <th>Plan Status</th>
                            <th>Gender</th>
                            <th>Start Date</th>
                            <th>End Date</th>
                            <th>Benefit Amount</th>
                            <th>Denial Reason</th>
                            <th>Terminate Date</th>
                            <th>Termination Reason</th>
                        </tr>
                        </thead>

                        <tbody>

                        <c:forEach items="${citizens}" var="citizen">

                            <tr>
                                <td class="fw-bold text-primary">
                                        ${citizen.citizenId}
                                </td>

                                <td class="fw-semibold">
                                        ${citizen.citizenName}
                                </td>

                                <td>${citizen.planName}</td>

                                <td>
                                    <c:choose>
                                        <c:when test="${citizen.planStatus == 'APPROVED'}">
                                            <span class="badge bg-success">
                                                    ${citizen.planStatus}
                                            </span>
                                        </c:when>

                                        <c:when test="${citizen.planStatus == 'DENIED'}">
                                            <span class="badge bg-danger">
                                                    ${citizen.planStatus}
                                            </span>
                                        </c:when>

                                        <c:when test="${citizen.planStatus == 'TERMINATED'}">
                                            <span class="badge bg-warning text-dark">
                                                    ${citizen.planStatus}
                                            </span>
                                        </c:when>

                                        <c:otherwise>
                                            <span class="badge bg-secondary">
                                                    ${citizen.planStatus}
                                            </span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>

                                <td>${citizen.gender}</td>
                                <td>${citizen.startDate}</td>
                                <td>${citizen.endDate}</td>
                                <td class="fw-semibold">
                                    ₹ ${citizen.benefitAmount}
                                </td>
                                <td>${citizen.denialReason}</td>
                                <td>${citizen.terminateDate}</td>
                                <td>${citizen.terminationReason}</td>

                            </tr>

                        </c:forEach>

                        </tbody>

                    </table>

                </div>

            </c:if>


            <!-- NO RECORDS -->
            <c:if test="${empty citizens}">

                <div class="empty-box">

                    <i class="bi bi-inbox"></i>

                    <h5 class="mt-3 fw-bold">
                        No Records Found!
                    </h5>

                    <p class="mb-0">
                        No citizen records match your search criteria.
                        Please try different filters.
                    </p>

                </div>

            </c:if>

        </div>
    </div>

</div>


<!-- EMAIL SUCCESS MESSAGE -->
<c:if test="${not empty msg}">
    <div class="container-fluid px-lg-5">
        <div class="alert alert-success alert-dismissible fade show">
            <i class="bi bi-check-circle-fill"></i>
                ${msg}
            <button type="button" class="btn-close"
                    data-bs-dismiss="alert"></button>
        </div>
    </div>
</c:if>

<!-- EMAIL ERROR MESSAGE -->
<c:if test="${not empty err}">
    <div class="container-fluid px-lg-5">
        <div class="alert alert-danger alert-dismissible fade show">
            <i class="bi bi-exclamation-circle-fill"></i>
                ${err}
            <button type="button" class="btn-close"
                    data-bs-dismiss="alert"></button>
        </div>
    </div>
</c:if>

<!-- EMAIL REPORT -->
<c:if test="${not empty citizens}">

    <div class="container-fluid px-lg-5 mb-5">

        <div class="card main-card">

            <div class="card-body p-4">

                <h5 class="fw-bold mb-3">
                    <i class="bi bi-envelope-paper text-primary"></i>
                    Email Report
                </h5>

                <form method="post" class="row g-3 align-items-end">

                    <div class="col-md-5">

                        <label class="form-label">
                            Recipient Email
                        </label>

                        <input type="email"
                               name="email"
                               class="form-control"
                               placeholder="Enter email address"
                               value="${email}"
                               required>

                    </div>

                    <!-- Preserve Search Filters -->

                    <input type="hidden" name="planName"
                           value="${searchRequest.planName}">

                    <input type="hidden" name="planStatus"
                           value="${searchRequest.planStatus}">

                    <input type="hidden" name="gender"
                           value="${searchRequest.gender}">

                    <input type="hidden" name="startDate"
                           value="${searchRequest.startDate}">

                    <input type="hidden" name="endDate"
                           value="${searchRequest.endDate}">

                    <!-- Send PDF -->

                    <div class="col-md-auto">

                        <button type="submit"
                                formaction="${pageContext.request.contextPath}/send-pdf"
                                class="btn btn-danger">

                            <i class="bi bi-file-earmark-pdf"></i>
                            Send PDF

                        </button>

                    </div>

                    <!-- Send Excel -->
                    <!-- DOWNLOAD PDF -->
                    <div class="col-md-auto">

                        <button type="submit"
                                formaction="${pageContext.request.contextPath}/download-pdf"
                                formnovalidate
                                class="btn btn-outline-danger">

                            <i class="bi bi-download"></i>
                            Download PDF

                        </button>

                    </div>

                    <!-- DOWNLOAD EXCEL -->
                    <div class="col-md-auto">

                        <button type="submit"
                                formaction="${pageContext.request.contextPath}/download-excel"
                                formnovalidate
                                class="btn btn-outline-success">

                            <i class="bi bi-download"></i>
                            Download Excel

                        </button>

                    </div>
                    <div class="col-md-auto">

                        <button type="submit"
                                formaction="${pageContext.request.contextPath}/send-excel"
                                class="btn btn-success">

                            <i class="bi bi-file-earmark-excel"></i>
                            Send Excel

                        </button>

                    </div>

                </form>

            </div>

        </div>

    </div>

</c:if>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
