package org.fg.audit;

import lombok.Getter;

@Getter
public enum AuditType {
    SYSTEM("System setting"),
    SIGN_IN("Sign in"),
    SIGN_UP("Sign up"),
    LOG_OUT("Log out"),
    DELETE_GROUP("Delete group"),
    CREATE_GROUP("Create group"),
    UPDATE_GROUP("Update group"),
    ADD_GROUP("Add group"),
    INVITE_USER("Invite user"),
    ADD_USER_TO_GROUP("Add user to group"),
    REMOVE_USER_FROM_GROUP("Remove user from group"),
    ADD_ROLE_TO_GROUP("Add role to group"),
    REMOVE_ROLE_FROM_GROUP("Remove role from group"),
    LOCK_USER("Lock user"),
    UNLOCK_USER("Unlock user"),
    DATA_GENERATION("Data generation"),
    GITHUB_DASHBOARD_REFRESH("GitHub dashboard refresh"),
    GITHUB_DASHBOARD_CREATE("GitHub dashboard create"),
    GITHUB_DASHBOARD_DELETE("GitHub dashboard delete"),
    DEPLOYMENT("Deployment"),
    LICENSE_APPROVE("License Approval"),
    LICENSE_REVIEW("License Review"),
    LICENSE_DECLINE("License Decline")  ;

    private final String value;

    AuditType(String value) {
        this.value = value;
    }
}
