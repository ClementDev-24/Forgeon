package org.fg.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import org.fg.BaseModel;

import java.util.List;

@Entity
@Table(name = "group")
public class GroupsModel extends BaseModel {
    private
    @Column(name = "roles")
    private List<Roles> roleList;
    @ManyToMany(mappedBy = "groupList")
    private List<InviteUserModel> inviteUserList;
}
