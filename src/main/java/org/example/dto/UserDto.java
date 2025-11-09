package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import io.swagger.v3.oas.annotations.media.Schema;


public class UserDto {

    @Schema(name = "用户名", example = "username", description = "des_user", format="format_user", type="string")
    @JsonPropertyDescription(value = "用户名")
    private String username;
    @Schema(name = "密码", example = "mima", description = "des_mima", format="format_mima", type="string")
    @JsonPropertyDescription(value = "密码")
    private String password;

    public UserDto() {}

    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void setPassword(String password){
        this.password = password;
    }
}
