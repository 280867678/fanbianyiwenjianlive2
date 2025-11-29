package com.cxw.hv_launch.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class InfoEntity implements Parcelable {
    public static final Parcelable.Creator<InfoEntity> CREATOR = new Creator();
    public final Notice notice;
    public final List<Token> token;
    public final Update update;

    /* loaded from: classes4.dex */
    public static class Creator implements Parcelable.Creator<InfoEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoEntity createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            Notice createFromParcel = Notice.CREATOR.createFromParcel(parcel);
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add(Token.CREATOR.createFromParcel(parcel));
                readInt--;
            }
            return new InfoEntity(createFromParcel, arrayList, Update.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfoEntity[] newArray(int i) {
            return new InfoEntity[i];
        }
    }

    /* loaded from: classes4.dex */
    public static final class Notice implements Parcelable {
        public static final Parcelable.Creator<Notice> CREATOR = new Creator();
        public final String content;
        public final int show;
        public final String title;

        /* loaded from: classes4.dex */
        public static class Creator implements Parcelable.Creator<Notice> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Notice createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new Notice(parcel.readString(), parcel.readInt(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Notice[] newArray(int i) {
                return new Notice[i];
            }
        }

        public Notice(String str, int i, String str2) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "title");
            this.content = str;
            this.show = i;
            this.title = str2;
        }

        public static /* synthetic */ Notice copy$default(Notice notice, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = notice.content;
            }
            if ((i2 & 2) != 0) {
                i = notice.show;
            }
            if ((i2 & 4) != 0) {
                str2 = notice.title;
            }
            return notice.copy(str, i, str2);
        }

        public final String component1() {
            return this.content;
        }

        public final int component2() {
            return this.show;
        }

        public final String component3() {
            return this.title;
        }

        public final Notice copy(String str, int i, String str2) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "title");
            return new Notice(str, i, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Notice)) {
                return false;
            }
            Notice notice = (Notice) obj;
            return C1907tw.OooO00o(this.content, notice.content) && this.show == notice.show && C1907tw.OooO00o(this.title, notice.title);
        }

        public final String getContent() {
            return this.content;
        }

        public final int getShow() {
            return this.show;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.content;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.show) * 31;
            String str2 = this.title;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Notice(content=" + this.content + ", show=" + this.show + ", title=" + this.title + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.content);
            parcel.writeInt(this.show);
            parcel.writeString(this.title);
        }
    }

    /* loaded from: classes4.dex */
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new Creator();
        public final String app;
        public final String token;

        /* loaded from: classes4.dex */
        public static class Creator implements Parcelable.Creator<Token> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new Token(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i) {
                return new Token[i];
            }
        }

        public Token(String str, String str2) {
            C1907tw.OooO0o0(str, "app");
            C1907tw.OooO0o0(str2, "token");
            this.app = str;
            this.token = str2;
        }

        public static /* synthetic */ Token copy$default(Token token, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = token.app;
            }
            if ((i & 2) != 0) {
                str2 = token.token;
            }
            return token.copy(str, str2);
        }

        public final String component1() {
            return this.app;
        }

        public final String component2() {
            return this.token;
        }

        public final Token copy(String str, String str2) {
            C1907tw.OooO0o0(str, "app");
            C1907tw.OooO0o0(str2, "token");
            return new Token(str, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            return C1907tw.OooO00o(this.app, token.app) && C1907tw.OooO00o(this.token, token.token);
        }

        public final String getApp() {
            return this.app;
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            String str = this.app;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.token;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Token(app=" + this.app + ", token=" + this.token + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeString(this.app);
            parcel.writeString(this.token);
        }
    }

    /* loaded from: classes4.dex */
    public static final class Update implements Parcelable {
        public static final Parcelable.Creator<Update> CREATOR = new Creator();
        public final int code;
        public final String tip;
        public final int update;
        public final String url;

        /* loaded from: classes4.dex */
        public static class Creator implements Parcelable.Creator<Update> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Update createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                return new Update(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Update[] newArray(int i) {
                return new Update[i];
            }
        }

        public Update(int i, String str, int i2, String str2) {
            C1907tw.OooO0o0(str, "tip");
            C1907tw.OooO0o0(str2, "url");
            this.code = i;
            this.tip = str;
            this.update = i2;
            this.url = str2;
        }

        public static /* synthetic */ Update copy$default(Update update, int i, String str, int i2, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = update.code;
            }
            if ((i3 & 2) != 0) {
                str = update.tip;
            }
            if ((i3 & 4) != 0) {
                i2 = update.update;
            }
            if ((i3 & 8) != 0) {
                str2 = update.url;
            }
            return update.copy(i, str, i2, str2);
        }

        public final int component1() {
            return this.code;
        }

        public final String component2() {
            return this.tip;
        }

        public final int component3() {
            return this.update;
        }

        public final String component4() {
            return this.url;
        }

        public final Update copy(int i, String str, int i2, String str2) {
            C1907tw.OooO0o0(str, "tip");
            C1907tw.OooO0o0(str2, "url");
            return new Update(i, str, i2, str2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Update)) {
                return false;
            }
            Update update = (Update) obj;
            return this.code == update.code && C1907tw.OooO00o(this.tip, update.tip) && this.update == update.update && C1907tw.OooO00o(this.url, update.url);
        }

        public final int getCode() {
            return this.code;
        }

        public final String getTip() {
            return this.tip;
        }

        public final int getUpdate() {
            return this.update;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i = this.code * 31;
            String str = this.tip;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.update) * 31;
            String str2 = this.url;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Update(code=" + this.code + ", tip=" + this.tip + ", update=" + this.update + ", url=" + this.url + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            parcel.writeInt(this.code);
            parcel.writeString(this.tip);
            parcel.writeInt(this.update);
            parcel.writeString(this.url);
        }
    }

    public InfoEntity(Notice notice, List<Token> list, Update update) {
        C1907tw.OooO0o0(notice, "notice");
        C1907tw.OooO0o0(list, "token");
        C1907tw.OooO0o0(update, "update");
        this.notice = notice;
        this.token = list;
        this.update = update;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InfoEntity copy$default(InfoEntity infoEntity, Notice notice, List list, Update update, int i, Object obj) {
        if ((i & 1) != 0) {
            notice = infoEntity.notice;
        }
        if ((i & 2) != 0) {
            list = infoEntity.token;
        }
        if ((i & 4) != 0) {
            update = infoEntity.update;
        }
        return infoEntity.copy(notice, list, update);
    }

    public final Notice component1() {
        return this.notice;
    }

    public final List<Token> component2() {
        return this.token;
    }

    public final Update component3() {
        return this.update;
    }

    public final InfoEntity copy(Notice notice, List<Token> list, Update update) {
        C1907tw.OooO0o0(notice, "notice");
        C1907tw.OooO0o0(list, "token");
        C1907tw.OooO0o0(update, "update");
        return new InfoEntity(notice, list, update);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoEntity)) {
            return false;
        }
        InfoEntity infoEntity = (InfoEntity) obj;
        return C1907tw.OooO00o(this.notice, infoEntity.notice) && C1907tw.OooO00o(this.token, infoEntity.token) && C1907tw.OooO00o(this.update, infoEntity.update);
    }

    public final Notice getNotice() {
        return this.notice;
    }

    public final List<Token> getToken() {
        return this.token;
    }

    public final Update getUpdate() {
        return this.update;
    }

    public int hashCode() {
        Notice notice = this.notice;
        int i = 0;
        int hashCode = (notice != null ? notice.hashCode() : 0) * 31;
        List<Token> list = this.token;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        Update update = this.update;
        if (update != null) {
            i = update.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "InfoEntity(notice=" + this.notice + ", token=" + this.token + ", update=" + this.update + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        this.notice.writeToParcel(parcel, 0);
        List<Token> list = this.token;
        parcel.writeInt(list.size());
        for (Token token : list) {
            token.writeToParcel(parcel, 0);
        }
        this.update.writeToParcel(parcel, 0);
    }
}
