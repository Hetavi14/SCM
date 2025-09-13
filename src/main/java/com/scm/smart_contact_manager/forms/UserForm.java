package com.scm.smart_contact_manager.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class UserForm {
      
    @NotBlank(message = "User name is required")
    @Size(min=3,message="Minimum 3 size is required")
    public String uname;
    @Email(message = "Invalid email address")
    @NotBlank(message = "Email is required")
    public String uemail;
    @NotBlank(message = "password is require")
    @Size(min=6,message = "Password should be enough length")
    public String upwd;
}
