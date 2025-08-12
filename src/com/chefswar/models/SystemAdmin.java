package com.chefswar.models;

import com.chefswar.enums.UserRole;

public class SystemAdmin extends User{
    public SystemAdmin(String id, String name,SystemAdmin admin){
        super(id,name, UserRole.SYSTEM_ADMIN);
    }
}
