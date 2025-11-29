package co.tinode.tinodesdk.model;

import p477jc.imui.commons.models.IUser;

/* loaded from: classes2.dex */
public class DefaultUser implements IUser {
    private String avatar;
    private String displayName;

    /* renamed from: id */
    private String f3957id;

    public DefaultUser(String str, String str2, String str3) {
        this.f3957id = str;
        this.displayName = str2;
        this.avatar = str3;
    }

    @Override // p477jc.imui.commons.models.IUser
    public String getId() {
        return this.f3957id;
    }

    @Override // p477jc.imui.commons.models.IUser
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // p477jc.imui.commons.models.IUser
    public String getAvatarFilePath() {
        return this.avatar;
    }

    public void setId(String str) {
        this.f3957id = str;
    }

    @Override // p477jc.imui.commons.models.IUser
    public void setDisplayName(String str) {
        this.displayName = str;
    }

    @Override // p477jc.imui.commons.models.IUser
    public String getAvatar() {
        return this.avatar;
    }

    @Override // p477jc.imui.commons.models.IUser
    public void setAvatar(String str) {
        this.avatar = str;
    }
}
