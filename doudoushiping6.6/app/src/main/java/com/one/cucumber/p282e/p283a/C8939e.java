package com.one.cucumber.p282e.p283a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.one.cucumber.constants.C8899c;
import com.one.cucumber.constants.C8917j;
import com.one.cucumber.entity.UploadInfo;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = "video_upload_info")
/* renamed from: com.one.cucumber.e.a.e */
/* loaded from: classes3.dex */
public class C8939e {
    @Column(name = "path")
    public String filePath;
    private Gson gson = new Gson();
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private int f29465id;
    @Column(name = C8899c.C8901b.f28958c)
    public String json;
    @Column(name = C8917j.C8921d.f29406c)
    public String myInviteCode;

    public UploadInfo getUploadVideoInfo() {
        try {
            if (!TextUtils.isEmpty(this.json)) {
                return (UploadInfo) this.gson.fromJson(this.json, (Class<Object>) UploadInfo.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public int getId() {
        return this.f29465id;
    }

    public void setId(int i) {
        this.f29465id = i;
    }

    public String getJson() {
        return this.json;
    }

    public void setJson(String str) {
        this.json = str;
    }

    public void setJson(UploadInfo uploadInfo) {
        if (uploadInfo != null) {
            try {
                this.json = this.gson.toJson(uploadInfo, UploadInfo.class);
            } catch (Exception unused) {
            }
        }
    }
}
