package org.example.datecj.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("b_user")
public class User {

    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    private String username;
    private String password;
}
