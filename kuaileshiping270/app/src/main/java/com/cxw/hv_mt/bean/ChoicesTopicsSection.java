package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class ChoicesTopicsSection implements oOO0O0O {
    public int choiceId;
    public String choiceTitle;
    public String coverImg;
    public String title;
    public int videoId;

    public ChoicesTopicsSection() {
        this(null, 0, 0, null, null, 31, null);
    }

    public ChoicesTopicsSection(String str, int i, int i2, String str2, String str3) {
        C1907tw.OooO0o0(str, "choiceTitle");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "coverImg");
        this.choiceTitle = str;
        this.choiceId = i;
        this.videoId = i2;
        this.title = str2;
        this.coverImg = str3;
    }

    public static /* synthetic */ ChoicesTopicsSection copy$default(ChoicesTopicsSection choicesTopicsSection, String str, int i, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = choicesTopicsSection.choiceTitle;
        }
        if ((i3 & 2) != 0) {
            i = choicesTopicsSection.choiceId;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = choicesTopicsSection.videoId;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str2 = choicesTopicsSection.title;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            str3 = choicesTopicsSection.coverImg;
        }
        return choicesTopicsSection.copy(str, i4, i5, str4, str3);
    }

    public final String component1() {
        return this.choiceTitle;
    }

    public final int component2() {
        return this.choiceId;
    }

    public final int component3() {
        return this.videoId;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.coverImg;
    }

    public final ChoicesTopicsSection copy(String str, int i, int i2, String str2, String str3) {
        C1907tw.OooO0o0(str, "choiceTitle");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "coverImg");
        return new ChoicesTopicsSection(str, i, i2, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChoicesTopicsSection)) {
            return false;
        }
        ChoicesTopicsSection choicesTopicsSection = (ChoicesTopicsSection) obj;
        return C1907tw.OooO00o(this.choiceTitle, choicesTopicsSection.choiceTitle) && this.choiceId == choicesTopicsSection.choiceId && this.videoId == choicesTopicsSection.videoId && C1907tw.OooO00o(this.title, choicesTopicsSection.title) && C1907tw.OooO00o(this.coverImg, choicesTopicsSection.coverImg);
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    public final String getChoiceTitle() {
        return this.choiceTitle;
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        String str = this.choiceTitle;
        int i = 0;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.choiceId) * 31) + this.videoId) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.coverImg;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.choiceTitle);
    }

    public final void setChoiceId(int i) {
        this.choiceId = i;
    }

    public final void setChoiceTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.choiceTitle = str;
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public String toString() {
        return "ChoicesTopicsSection(choiceTitle=" + this.choiceTitle + ", choiceId=" + this.choiceId + ", videoId=" + this.videoId + ", title=" + this.title + ", coverImg=" + this.coverImg + ")";
    }

    public /* synthetic */ ChoicesTopicsSection(String str, int i, int i2, String str2, String str3, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3);
    }
}
