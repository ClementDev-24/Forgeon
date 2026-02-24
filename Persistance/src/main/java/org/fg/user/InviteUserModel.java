package org.fg.user;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import org.fg.BaseModel;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Entity
@Table(name = "invite_user")
public class InviteUserModel extends BaseModel {
    @OnDelete(action = OnDeleteAction.CASCADE)
    private List<GroupsModel> groupList;
}
