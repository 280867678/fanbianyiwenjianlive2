package com.niming.weipaglobal.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CdnModel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipaglobal/model/CdnModel;", "", "id", "", "ts", "", "(ILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getTs", "()Ljava/lang/String;", "setTs", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.a.a.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes2.dex */
public final class CdnModel {

    /* renamed from: a */
    private int f28623a;
    @NotNull

    /* renamed from: b */
    private String f28624b;

    @NotNull
    /* renamed from: a */
    public static /* synthetic */ CdnModel m12273a(CdnModel aVar, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aVar.f28623a;
        }
        if ((i2 & 2) != 0) {
            str = aVar.f28624b;
        }
        return aVar.m12274a(i, str);
    }

    @NotNull
    /* renamed from: a */
    public final CdnModel m12274a(int i, @NotNull String ts) {
        Intrinsics.checkParameterIsNotNull(ts, "ts");
        return new CdnModel(i, ts);
    }

    /* renamed from: c */
    public final int m12270c() {
        return this.f28623a;
    }

    @NotNull
    /* renamed from: d */
    public final String m12269d() {
        return this.f28624b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CdnModel) {
                CdnModel aVar = (CdnModel) obj;
                if (!(this.f28623a == aVar.f28623a) || !Intrinsics.areEqual(this.f28624b, aVar.f28624b)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.f28623a * 31;
        String str = this.f28624b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CdnModel(id=" + this.f28623a + ", ts=" + this.f28624b + ")";
    }

    public CdnModel(int i, @NotNull String ts) {
        Intrinsics.checkParameterIsNotNull(ts, "ts");
        this.f28623a = i;
        this.f28624b = ts;
    }

    /* renamed from: a */
    public final int m12276a() {
        return this.f28623a;
    }

    /* renamed from: a */
    public final void m12275a(int i) {
        this.f28623a = i;
    }

    /* renamed from: a */
    public final void m12272a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f28624b = str;
    }

    @NotNull
    /* renamed from: b */
    public final String m12271b() {
        return this.f28624b;
    }
}
