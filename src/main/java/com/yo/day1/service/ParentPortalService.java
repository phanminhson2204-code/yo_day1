package com.yo.day1.service;

import com.yo.day1.common.exception.BadRequestException;
import com.yo.day1.common.exception.NotFoundException;
import com.yo.day1.dto.parent.ParentDashboarResponse;

public interface ParentPortalService {
    ParentDashboarResponse getDashboard(String name) throws BadRequestException, NotFoundException;
}
