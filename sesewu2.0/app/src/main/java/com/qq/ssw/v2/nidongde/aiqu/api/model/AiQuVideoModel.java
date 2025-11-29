package com.qq.ssw.v2.nidongde.aiqu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AiQuVideoModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel */
/* loaded from: classes.dex */
public final class AiQuVideoModel {
    private final String cover;

    /* renamed from: id */
    private final int f2700id;
    private final String name;
    private final String video_url;

    public AiQuVideoModel(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cover");
        this.f2700id = i;
        this.name = str;
        this.cover = str2;
        this.video_url = str3;
    }

    public static /* synthetic */ AiQuVideoModel copy$default(AiQuVideoModel aiQuVideoModel, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aiQuVideoModel.f2700id;
        }
        if ((i2 & 2) != 0) {
            str = aiQuVideoModel.name;
        }
        if ((i2 & 4) != 0) {
            str2 = aiQuVideoModel.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = aiQuVideoModel.video_url;
        }
        return aiQuVideoModel.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f2700id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.cover;
    }

    public final String component4() {
        return this.video_url;
    }

    public final AiQuVideoModel copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "cover");
        return new AiQuVideoModel(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuVideoModel)) {
            return false;
        }
        AiQuVideoModel aiQuVideoModel = (AiQuVideoModel) obj;
        return this.f2700id == aiQuVideoModel.f2700id && C5964j.m2157a(this.name, aiQuVideoModel.name) && C5964j.m2157a(this.cover, aiQuVideoModel.cover) && C5964j.m2157a(this.video_url, aiQuVideoModel.video_url);
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f2700id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        int S = outline.m3647S(this.cover, outline.m3647S(this.name, Integer.hashCode(this.f2700id) * 31, 31), 31);
        String str = this.video_url;
        return S + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AiQuVideoModel(id=");
        T.append(this.f2700id);
        T.append(", name=");
        T.append(this.name);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", video_url=");
        T.append((Object) this.video_url);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ AiQuVideoModel(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker fVar) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, str3);
    }
}
