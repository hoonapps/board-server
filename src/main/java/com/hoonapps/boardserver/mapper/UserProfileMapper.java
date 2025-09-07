package com.hoonapps.boardserver.mapper;

import com.hoonapps.boardserver.dto.UserDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserProfileMapper {
    UserDTO getUserProfile(@Param("id") String id);

    int insertUserProfile(UserDTO userDTO);

    int updateUserProfile(UserDTO userDTO);

    int deleteUserProfile(@Param("id") String id);

    int register(UserDTO userDTO);

    UserDTO findByIdAndPassword(@Param("id") String id,
                                @Param("password") String password);

    int idCheck(@Param("userId") String userId);

    int updatePassword(UserDTO userDTO);

    int updateAddress(UserDTO userDTO);
}
