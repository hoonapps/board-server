package com.hoonapps.boardserver.dto.response;

import com.hoonapps.boardserver.dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserInfoResponse {
    private com.hoonapps.boardserver.dto.UserDTO userDTO;
}