package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class ProgramInformation {
    @Nullable

    /* renamed from: a */
    public final String f17191a;
    @Nullable

    /* renamed from: b */
    public final String f17192b;
    @Nullable

    /* renamed from: c */
    public final String f17193c;
    @Nullable

    /* renamed from: d */
    public final String f17194d;
    @Nullable

    /* renamed from: e */
    public final String f17195e;

    public ProgramInformation(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f17191a = str;
        this.f17192b = str2;
        this.f17193c = str3;
        this.f17194d = str4;
        this.f17195e = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramInformation)) {
            return false;
        }
        ProgramInformation programInformation = (ProgramInformation) obj;
        return Util.m25334a((Object) this.f17191a, (Object) programInformation.f17191a) && Util.m25334a((Object) this.f17192b, (Object) programInformation.f17192b) && Util.m25334a((Object) this.f17193c, (Object) programInformation.f17193c) && Util.m25334a((Object) this.f17194d, (Object) programInformation.f17194d) && Util.m25334a((Object) this.f17195e, (Object) programInformation.f17195e);
    }

    public int hashCode() {
        String str = this.f17191a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17192b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17193c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f17194d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f17195e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
