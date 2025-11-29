package com.cxw.hv_mhsp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class NavEntity implements Parcelable {
    public static final Parcelable.Creator<NavEntity> CREATOR = new Creator();
    public final List<Nav> nav;
    public final List<Tag> tag;

    /* loaded from: classes5.dex */
    public static class Creator implements Parcelable.Creator<NavEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavEntity createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add(Nav.CREATOR.createFromParcel(parcel));
                readInt--;
            }
            int readInt2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt2);
            while (readInt2 != 0) {
                arrayList2.add(Tag.CREATOR.createFromParcel(parcel));
                readInt2--;
            }
            return new NavEntity(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NavEntity[] newArray(int i) {
            return new NavEntity[i];
        }
    }

    /* loaded from: classes5.dex */
    public static final class Nav implements Parcelable {
        public static final Parcelable.Creator<Nav> CREATOR = new Creator();
        public final List<Fnav> fnav;
        public final int nav_amount;
        public final int nav_cid;
        public final int nav_id;
        public final int nav_number;
        public final int nav_oid;
        public final String nav_pic;
        public final int nav_pid;
        public final int nav_random;
        public final int nav_state;
        public final int nav_status;
        public final int nav_target;
        public final String nav_tips;
        public final String nav_title;
        public final int nav_type;

        /* loaded from: classes5.dex */
        public static class Creator implements Parcelable.Creator<Nav> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Nav createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList.add(Fnav.CREATOR.createFromParcel(parcel));
                    readInt--;
                }
                return new Nav(arrayList, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Nav[] newArray(int i) {
                return new Nav[i];
            }
        }

        /* loaded from: classes5.dex */
        public static final class Fnav implements Parcelable {
            public static final Parcelable.Creator<Fnav> CREATOR = new Creator();
            public final int nav_amount;
            public final int nav_cid;
            public final int nav_id;
            public final int nav_number;
            public final int nav_oid;
            public final String nav_pic;
            public final int nav_pid;
            public final int nav_random;
            public final int nav_state;
            public final int nav_status;
            public final int nav_target;
            public final String nav_tips;
            public final String nav_title;
            public final int nav_type;

            /* loaded from: classes5.dex */
            public static class Creator implements Parcelable.Creator<Fnav> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Fnav createFromParcel(Parcel parcel) {
                    C1907tw.OooO0o0(parcel, "in");
                    return new Fnav(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Fnav[] newArray(int i) {
                    return new Fnav[i];
                }
            }

            public Fnav() {
                this(0, 0, 0, 0, 0, null, 0, 0, 0, 0, 0, null, null, 0, 16383, null);
            }

            public Fnav(int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11) {
                C1907tw.OooO0o0(str, "nav_pic");
                C1907tw.OooO0o0(str2, "nav_tips");
                C1907tw.OooO0o0(str3, "nav_title");
                this.nav_amount = i;
                this.nav_cid = i2;
                this.nav_id = i3;
                this.nav_number = i4;
                this.nav_oid = i5;
                this.nav_pic = str;
                this.nav_pid = i6;
                this.nav_random = i7;
                this.nav_state = i8;
                this.nav_status = i9;
                this.nav_target = i10;
                this.nav_tips = str2;
                this.nav_title = str3;
                this.nav_type = i11;
            }

            public final int component1() {
                return this.nav_amount;
            }

            public final int component10() {
                return this.nav_status;
            }

            public final int component11() {
                return this.nav_target;
            }

            public final String component12() {
                return this.nav_tips;
            }

            public final String component13() {
                return this.nav_title;
            }

            public final int component14() {
                return this.nav_type;
            }

            public final int component2() {
                return this.nav_cid;
            }

            public final int component3() {
                return this.nav_id;
            }

            public final int component4() {
                return this.nav_number;
            }

            public final int component5() {
                return this.nav_oid;
            }

            public final String component6() {
                return this.nav_pic;
            }

            public final int component7() {
                return this.nav_pid;
            }

            public final int component8() {
                return this.nav_random;
            }

            public final int component9() {
                return this.nav_state;
            }

            public final Fnav copy(int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11) {
                C1907tw.OooO0o0(str, "nav_pic");
                C1907tw.OooO0o0(str2, "nav_tips");
                C1907tw.OooO0o0(str3, "nav_title");
                return new Fnav(i, i2, i3, i4, i5, str, i6, i7, i8, i9, i10, str2, str3, i11);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Fnav)) {
                    return false;
                }
                Fnav fnav = (Fnav) obj;
                return this.nav_amount == fnav.nav_amount && this.nav_cid == fnav.nav_cid && this.nav_id == fnav.nav_id && this.nav_number == fnav.nav_number && this.nav_oid == fnav.nav_oid && C1907tw.OooO00o(this.nav_pic, fnav.nav_pic) && this.nav_pid == fnav.nav_pid && this.nav_random == fnav.nav_random && this.nav_state == fnav.nav_state && this.nav_status == fnav.nav_status && this.nav_target == fnav.nav_target && C1907tw.OooO00o(this.nav_tips, fnav.nav_tips) && C1907tw.OooO00o(this.nav_title, fnav.nav_title) && this.nav_type == fnav.nav_type;
            }

            public final int getNav_amount() {
                return this.nav_amount;
            }

            public final int getNav_cid() {
                return this.nav_cid;
            }

            public final int getNav_id() {
                return this.nav_id;
            }

            public final int getNav_number() {
                return this.nav_number;
            }

            public final int getNav_oid() {
                return this.nav_oid;
            }

            public final String getNav_pic() {
                return this.nav_pic;
            }

            public final int getNav_pid() {
                return this.nav_pid;
            }

            public final int getNav_random() {
                return this.nav_random;
            }

            public final int getNav_state() {
                return this.nav_state;
            }

            public final int getNav_status() {
                return this.nav_status;
            }

            public final int getNav_target() {
                return this.nav_target;
            }

            public final String getNav_tips() {
                return this.nav_tips;
            }

            public final String getNav_title() {
                return this.nav_title;
            }

            public final int getNav_type() {
                return this.nav_type;
            }

            public int hashCode() {
                int i = ((((((((this.nav_amount * 31) + this.nav_cid) * 31) + this.nav_id) * 31) + this.nav_number) * 31) + this.nav_oid) * 31;
                String str = this.nav_pic;
                int i2 = 0;
                int hashCode = (((((((((((i + (str != null ? str.hashCode() : 0)) * 31) + this.nav_pid) * 31) + this.nav_random) * 31) + this.nav_state) * 31) + this.nav_status) * 31) + this.nav_target) * 31;
                String str2 = this.nav_tips;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.nav_title;
                if (str3 != null) {
                    i2 = str3.hashCode();
                }
                return ((hashCode2 + i2) * 31) + this.nav_type;
            }

            public String toString() {
                return "Fnav(nav_amount=" + this.nav_amount + ", nav_cid=" + this.nav_cid + ", nav_id=" + this.nav_id + ", nav_number=" + this.nav_number + ", nav_oid=" + this.nav_oid + ", nav_pic=" + this.nav_pic + ", nav_pid=" + this.nav_pid + ", nav_random=" + this.nav_random + ", nav_state=" + this.nav_state + ", nav_status=" + this.nav_status + ", nav_target=" + this.nav_target + ", nav_tips=" + this.nav_tips + ", nav_title=" + this.nav_title + ", nav_type=" + this.nav_type + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                C1907tw.OooO0o0(parcel, "parcel");
                parcel.writeInt(this.nav_amount);
                parcel.writeInt(this.nav_cid);
                parcel.writeInt(this.nav_id);
                parcel.writeInt(this.nav_number);
                parcel.writeInt(this.nav_oid);
                parcel.writeString(this.nav_pic);
                parcel.writeInt(this.nav_pid);
                parcel.writeInt(this.nav_random);
                parcel.writeInt(this.nav_state);
                parcel.writeInt(this.nav_status);
                parcel.writeInt(this.nav_target);
                parcel.writeString(this.nav_tips);
                parcel.writeString(this.nav_title);
                parcel.writeInt(this.nav_type);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public /* synthetic */ Fnav(int r17, int r18, int r19, int r20, int r21, java.lang.String r22, int r23, int r24, int r25, int r26, int r27, java.lang.String r28, java.lang.String r29, int r30, int r31, com.google.android.exoplayer2.util.C1728ow r32) {
                /*
                    r16 = this;
                    r0 = r31
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L9
                    r1 = 0
                    goto Lb
                L9:
                    r1 = r17
                Lb:
                    r3 = r0 & 2
                    if (r3 == 0) goto L11
                    r3 = 0
                    goto L13
                L11:
                    r3 = r18
                L13:
                    r4 = r0 & 4
                    if (r4 == 0) goto L19
                    r4 = 0
                    goto L1b
                L19:
                    r4 = r19
                L1b:
                    r5 = r0 & 8
                    if (r5 == 0) goto L21
                    r5 = 0
                    goto L23
                L21:
                    r5 = r20
                L23:
                    r6 = r0 & 16
                    if (r6 == 0) goto L29
                    r6 = 0
                    goto L2b
                L29:
                    r6 = r21
                L2b:
                    r7 = r0 & 32
                    java.lang.String r8 = ""
                    if (r7 == 0) goto L33
                    r7 = r8
                    goto L35
                L33:
                    r7 = r22
                L35:
                    r9 = r0 & 64
                    if (r9 == 0) goto L3b
                    r9 = 0
                    goto L3d
                L3b:
                    r9 = r23
                L3d:
                    r10 = r0 & 128(0x80, float:1.794E-43)
                    if (r10 == 0) goto L43
                    r10 = 0
                    goto L45
                L43:
                    r10 = r24
                L45:
                    r11 = r0 & 256(0x100, float:3.59E-43)
                    if (r11 == 0) goto L4b
                    r11 = 0
                    goto L4d
                L4b:
                    r11 = r25
                L4d:
                    r12 = r0 & 512(0x200, float:7.175E-43)
                    if (r12 == 0) goto L53
                    r12 = 0
                    goto L55
                L53:
                    r12 = r26
                L55:
                    r13 = r0 & 1024(0x400, float:1.435E-42)
                    if (r13 == 0) goto L5b
                    r13 = 0
                    goto L5d
                L5b:
                    r13 = r27
                L5d:
                    r14 = r0 & 2048(0x800, float:2.87E-42)
                    if (r14 == 0) goto L63
                    r14 = r8
                    goto L65
                L63:
                    r14 = r28
                L65:
                    r15 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r15 == 0) goto L6a
                    goto L6c
                L6a:
                    r8 = r29
                L6c:
                    r0 = r0 & 8192(0x2000, float:1.14794E-41)
                    if (r0 == 0) goto L71
                    goto L73
                L71:
                    r2 = r30
                L73:
                    r17 = r16
                    r18 = r1
                    r19 = r3
                    r20 = r4
                    r21 = r5
                    r22 = r6
                    r23 = r7
                    r24 = r9
                    r25 = r10
                    r26 = r11
                    r27 = r12
                    r28 = r13
                    r29 = r14
                    r30 = r8
                    r31 = r2
                    r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_mhsp.bean.NavEntity.Nav.Fnav.<init>(int, int, int, int, int, java.lang.String, int, int, int, int, int, java.lang.String, java.lang.String, int, int, com.google.android.exoplayer2.util.ow):void");
            }
        }

        public Nav(List<Fnav> list, int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11) {
            C1907tw.OooO0o0(list, "fnav");
            C1907tw.OooO0o0(str, "nav_pic");
            C1907tw.OooO0o0(str2, "nav_tips");
            C1907tw.OooO0o0(str3, "nav_title");
            this.fnav = list;
            this.nav_amount = i;
            this.nav_cid = i2;
            this.nav_id = i3;
            this.nav_number = i4;
            this.nav_oid = i5;
            this.nav_pic = str;
            this.nav_pid = i6;
            this.nav_random = i7;
            this.nav_state = i8;
            this.nav_status = i9;
            this.nav_target = i10;
            this.nav_tips = str2;
            this.nav_title = str3;
            this.nav_type = i11;
        }

        public final List<Fnav> component1() {
            return this.fnav;
        }

        public final int component10() {
            return this.nav_state;
        }

        public final int component11() {
            return this.nav_status;
        }

        public final int component12() {
            return this.nav_target;
        }

        public final String component13() {
            return this.nav_tips;
        }

        public final String component14() {
            return this.nav_title;
        }

        public final int component15() {
            return this.nav_type;
        }

        public final int component2() {
            return this.nav_amount;
        }

        public final int component3() {
            return this.nav_cid;
        }

        public final int component4() {
            return this.nav_id;
        }

        public final int component5() {
            return this.nav_number;
        }

        public final int component6() {
            return this.nav_oid;
        }

        public final String component7() {
            return this.nav_pic;
        }

        public final int component8() {
            return this.nav_pid;
        }

        public final int component9() {
            return this.nav_random;
        }

        public final Nav copy(List<Fnav> list, int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11) {
            C1907tw.OooO0o0(list, "fnav");
            C1907tw.OooO0o0(str, "nav_pic");
            C1907tw.OooO0o0(str2, "nav_tips");
            C1907tw.OooO0o0(str3, "nav_title");
            return new Nav(list, i, i2, i3, i4, i5, str, i6, i7, i8, i9, i10, str2, str3, i11);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Nav)) {
                return false;
            }
            Nav nav = (Nav) obj;
            return C1907tw.OooO00o(this.fnav, nav.fnav) && this.nav_amount == nav.nav_amount && this.nav_cid == nav.nav_cid && this.nav_id == nav.nav_id && this.nav_number == nav.nav_number && this.nav_oid == nav.nav_oid && C1907tw.OooO00o(this.nav_pic, nav.nav_pic) && this.nav_pid == nav.nav_pid && this.nav_random == nav.nav_random && this.nav_state == nav.nav_state && this.nav_status == nav.nav_status && this.nav_target == nav.nav_target && C1907tw.OooO00o(this.nav_tips, nav.nav_tips) && C1907tw.OooO00o(this.nav_title, nav.nav_title) && this.nav_type == nav.nav_type;
        }

        public final List<Fnav> getFnav() {
            return this.fnav;
        }

        public final int getNav_amount() {
            return this.nav_amount;
        }

        public final int getNav_cid() {
            return this.nav_cid;
        }

        public final int getNav_id() {
            return this.nav_id;
        }

        public final int getNav_number() {
            return this.nav_number;
        }

        public final int getNav_oid() {
            return this.nav_oid;
        }

        public final String getNav_pic() {
            return this.nav_pic;
        }

        public final int getNav_pid() {
            return this.nav_pid;
        }

        public final int getNav_random() {
            return this.nav_random;
        }

        public final int getNav_state() {
            return this.nav_state;
        }

        public final int getNav_status() {
            return this.nav_status;
        }

        public final int getNav_target() {
            return this.nav_target;
        }

        public final String getNav_tips() {
            return this.nav_tips;
        }

        public final String getNav_title() {
            return this.nav_title;
        }

        public final int getNav_type() {
            return this.nav_type;
        }

        public int hashCode() {
            List<Fnav> list = this.fnav;
            int i = 0;
            int hashCode = (((((((((((list != null ? list.hashCode() : 0) * 31) + this.nav_amount) * 31) + this.nav_cid) * 31) + this.nav_id) * 31) + this.nav_number) * 31) + this.nav_oid) * 31;
            String str = this.nav_pic;
            int hashCode2 = (((((((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.nav_pid) * 31) + this.nav_random) * 31) + this.nav_state) * 31) + this.nav_status) * 31) + this.nav_target) * 31;
            String str2 = this.nav_tips;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.nav_title;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return ((hashCode3 + i) * 31) + this.nav_type;
        }

        public String toString() {
            return "Nav(fnav=" + this.fnav + ", nav_amount=" + this.nav_amount + ", nav_cid=" + this.nav_cid + ", nav_id=" + this.nav_id + ", nav_number=" + this.nav_number + ", nav_oid=" + this.nav_oid + ", nav_pic=" + this.nav_pic + ", nav_pid=" + this.nav_pid + ", nav_random=" + this.nav_random + ", nav_state=" + this.nav_state + ", nav_status=" + this.nav_status + ", nav_target=" + this.nav_target + ", nav_tips=" + this.nav_tips + ", nav_title=" + this.nav_title + ", nav_type=" + this.nav_type + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            List<Fnav> list = this.fnav;
            parcel.writeInt(list.size());
            for (Fnav fnav : list) {
                fnav.writeToParcel(parcel, 0);
            }
            parcel.writeInt(this.nav_amount);
            parcel.writeInt(this.nav_cid);
            parcel.writeInt(this.nav_id);
            parcel.writeInt(this.nav_number);
            parcel.writeInt(this.nav_oid);
            parcel.writeString(this.nav_pic);
            parcel.writeInt(this.nav_pid);
            parcel.writeInt(this.nav_random);
            parcel.writeInt(this.nav_state);
            parcel.writeInt(this.nav_status);
            parcel.writeInt(this.nav_target);
            parcel.writeString(this.nav_tips);
            parcel.writeString(this.nav_title);
            parcel.writeInt(this.nav_type);
        }
    }

    /* loaded from: classes5.dex */
    public static final class Tag implements Parcelable {
        public static final Parcelable.Creator<Tag> CREATOR = new Creator();
        public final List<Ftag> ftag;
        public final int tag_cid;
        public final String tag_ename;
        public final int tag_id;
        public final String tag_list;
        public final String tag_name;
        public final int tag_pid;

        /* loaded from: classes5.dex */
        public static class Creator implements Parcelable.Creator<Tag> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Tag createFromParcel(Parcel parcel) {
                C1907tw.OooO0o0(parcel, "in");
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                while (readInt != 0) {
                    arrayList.add(Ftag.CREATOR.createFromParcel(parcel));
                    readInt--;
                }
                return new Tag(arrayList, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Tag[] newArray(int i) {
                return new Tag[i];
            }
        }

        /* loaded from: classes5.dex */
        public static final class Ftag implements Parcelable {
            public static final Parcelable.Creator<Ftag> CREATOR = new Creator();
            public final int tag_cid;
            public final String tag_ename;
            public final int tag_id;
            public final String tag_list;
            public final String tag_name;
            public final int tag_pid;

            /* loaded from: classes5.dex */
            public static class Creator implements Parcelable.Creator<Ftag> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Ftag createFromParcel(Parcel parcel) {
                    C1907tw.OooO0o0(parcel, "in");
                    return new Ftag(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Ftag[] newArray(int i) {
                    return new Ftag[i];
                }
            }

            public Ftag(int i, String str, int i2, String str2, String str3, int i3) {
                C1907tw.OooO0o0(str, "tag_ename");
                C1907tw.OooO0o0(str2, "tag_list");
                C1907tw.OooO0o0(str3, "tag_name");
                this.tag_cid = i;
                this.tag_ename = str;
                this.tag_id = i2;
                this.tag_list = str2;
                this.tag_name = str3;
                this.tag_pid = i3;
            }

            public static /* synthetic */ Ftag copy$default(Ftag ftag, int i, String str, int i2, String str2, String str3, int i3, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    i = ftag.tag_cid;
                }
                if ((i4 & 2) != 0) {
                    str = ftag.tag_ename;
                }
                String str4 = str;
                if ((i4 & 4) != 0) {
                    i2 = ftag.tag_id;
                }
                int i5 = i2;
                if ((i4 & 8) != 0) {
                    str2 = ftag.tag_list;
                }
                String str5 = str2;
                if ((i4 & 16) != 0) {
                    str3 = ftag.tag_name;
                }
                String str6 = str3;
                if ((i4 & 32) != 0) {
                    i3 = ftag.tag_pid;
                }
                return ftag.copy(i, str4, i5, str5, str6, i3);
            }

            public final int component1() {
                return this.tag_cid;
            }

            public final String component2() {
                return this.tag_ename;
            }

            public final int component3() {
                return this.tag_id;
            }

            public final String component4() {
                return this.tag_list;
            }

            public final String component5() {
                return this.tag_name;
            }

            public final int component6() {
                return this.tag_pid;
            }

            public final Ftag copy(int i, String str, int i2, String str2, String str3, int i3) {
                C1907tw.OooO0o0(str, "tag_ename");
                C1907tw.OooO0o0(str2, "tag_list");
                C1907tw.OooO0o0(str3, "tag_name");
                return new Ftag(i, str, i2, str2, str3, i3);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Ftag)) {
                    return false;
                }
                Ftag ftag = (Ftag) obj;
                return this.tag_cid == ftag.tag_cid && C1907tw.OooO00o(this.tag_ename, ftag.tag_ename) && this.tag_id == ftag.tag_id && C1907tw.OooO00o(this.tag_list, ftag.tag_list) && C1907tw.OooO00o(this.tag_name, ftag.tag_name) && this.tag_pid == ftag.tag_pid;
            }

            public final int getTag_cid() {
                return this.tag_cid;
            }

            public final String getTag_ename() {
                return this.tag_ename;
            }

            public final int getTag_id() {
                return this.tag_id;
            }

            public final String getTag_list() {
                return this.tag_list;
            }

            public final String getTag_name() {
                return this.tag_name;
            }

            public final int getTag_pid() {
                return this.tag_pid;
            }

            public int hashCode() {
                int i = this.tag_cid * 31;
                String str = this.tag_ename;
                int i2 = 0;
                int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.tag_id) * 31;
                String str2 = this.tag_list;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.tag_name;
                if (str3 != null) {
                    i2 = str3.hashCode();
                }
                return ((hashCode2 + i2) * 31) + this.tag_pid;
            }

            public String toString() {
                return "Ftag(tag_cid=" + this.tag_cid + ", tag_ename=" + this.tag_ename + ", tag_id=" + this.tag_id + ", tag_list=" + this.tag_list + ", tag_name=" + this.tag_name + ", tag_pid=" + this.tag_pid + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                C1907tw.OooO0o0(parcel, "parcel");
                parcel.writeInt(this.tag_cid);
                parcel.writeString(this.tag_ename);
                parcel.writeInt(this.tag_id);
                parcel.writeString(this.tag_list);
                parcel.writeString(this.tag_name);
                parcel.writeInt(this.tag_pid);
            }
        }

        public Tag(List<Ftag> list, int i, String str, int i2, String str2, String str3, int i3) {
            C1907tw.OooO0o0(list, "ftag");
            C1907tw.OooO0o0(str, "tag_ename");
            C1907tw.OooO0o0(str2, "tag_list");
            C1907tw.OooO0o0(str3, "tag_name");
            this.ftag = list;
            this.tag_cid = i;
            this.tag_ename = str;
            this.tag_id = i2;
            this.tag_list = str2;
            this.tag_name = str3;
            this.tag_pid = i3;
        }

        public static /* synthetic */ Tag copy$default(Tag tag, List list, int i, String str, int i2, String str2, String str3, int i3, int i4, Object obj) {
            List<Ftag> list2 = list;
            if ((i4 & 1) != 0) {
                list2 = tag.ftag;
            }
            if ((i4 & 2) != 0) {
                i = tag.tag_cid;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                str = tag.tag_ename;
            }
            String str4 = str;
            if ((i4 & 8) != 0) {
                i2 = tag.tag_id;
            }
            int i6 = i2;
            if ((i4 & 16) != 0) {
                str2 = tag.tag_list;
            }
            String str5 = str2;
            if ((i4 & 32) != 0) {
                str3 = tag.tag_name;
            }
            String str6 = str3;
            if ((i4 & 64) != 0) {
                i3 = tag.tag_pid;
            }
            return tag.copy(list2, i5, str4, i6, str5, str6, i3);
        }

        public final List<Ftag> component1() {
            return this.ftag;
        }

        public final int component2() {
            return this.tag_cid;
        }

        public final String component3() {
            return this.tag_ename;
        }

        public final int component4() {
            return this.tag_id;
        }

        public final String component5() {
            return this.tag_list;
        }

        public final String component6() {
            return this.tag_name;
        }

        public final int component7() {
            return this.tag_pid;
        }

        public final Tag copy(List<Ftag> list, int i, String str, int i2, String str2, String str3, int i3) {
            C1907tw.OooO0o0(list, "ftag");
            C1907tw.OooO0o0(str, "tag_ename");
            C1907tw.OooO0o0(str2, "tag_list");
            C1907tw.OooO0o0(str3, "tag_name");
            return new Tag(list, i, str, i2, str2, str3, i3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return C1907tw.OooO00o(this.ftag, tag.ftag) && this.tag_cid == tag.tag_cid && C1907tw.OooO00o(this.tag_ename, tag.tag_ename) && this.tag_id == tag.tag_id && C1907tw.OooO00o(this.tag_list, tag.tag_list) && C1907tw.OooO00o(this.tag_name, tag.tag_name) && this.tag_pid == tag.tag_pid;
        }

        public final List<Ftag> getFtag() {
            return this.ftag;
        }

        public final int getTag_cid() {
            return this.tag_cid;
        }

        public final String getTag_ename() {
            return this.tag_ename;
        }

        public final int getTag_id() {
            return this.tag_id;
        }

        public final String getTag_list() {
            return this.tag_list;
        }

        public final String getTag_name() {
            return this.tag_name;
        }

        public final int getTag_pid() {
            return this.tag_pid;
        }

        public int hashCode() {
            List<Ftag> list = this.ftag;
            int i = 0;
            int hashCode = (((list != null ? list.hashCode() : 0) * 31) + this.tag_cid) * 31;
            String str = this.tag_ename;
            int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.tag_id) * 31;
            String str2 = this.tag_list;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.tag_name;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return ((hashCode3 + i) * 31) + this.tag_pid;
        }

        public String toString() {
            return "Tag(ftag=" + this.ftag + ", tag_cid=" + this.tag_cid + ", tag_ename=" + this.tag_ename + ", tag_id=" + this.tag_id + ", tag_list=" + this.tag_list + ", tag_name=" + this.tag_name + ", tag_pid=" + this.tag_pid + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C1907tw.OooO0o0(parcel, "parcel");
            List<Ftag> list = this.ftag;
            parcel.writeInt(list.size());
            for (Ftag ftag : list) {
                ftag.writeToParcel(parcel, 0);
            }
            parcel.writeInt(this.tag_cid);
            parcel.writeString(this.tag_ename);
            parcel.writeInt(this.tag_id);
            parcel.writeString(this.tag_list);
            parcel.writeString(this.tag_name);
            parcel.writeInt(this.tag_pid);
        }
    }

    public NavEntity(List<Nav> list, List<Tag> list2) {
        C1907tw.OooO0o0(list, "nav");
        C1907tw.OooO0o0(list2, "tag");
        this.nav = list;
        this.tag = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavEntity copy$default(NavEntity navEntity, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = navEntity.nav;
        }
        if ((i & 2) != 0) {
            list2 = navEntity.tag;
        }
        return navEntity.copy(list, list2);
    }

    public final List<Nav> component1() {
        return this.nav;
    }

    public final List<Tag> component2() {
        return this.tag;
    }

    public final NavEntity copy(List<Nav> list, List<Tag> list2) {
        C1907tw.OooO0o0(list, "nav");
        C1907tw.OooO0o0(list2, "tag");
        return new NavEntity(list, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavEntity)) {
            return false;
        }
        NavEntity navEntity = (NavEntity) obj;
        return C1907tw.OooO00o(this.nav, navEntity.nav) && C1907tw.OooO00o(this.tag, navEntity.tag);
    }

    public final List<Nav> getNav() {
        return this.nav;
    }

    public final List<Tag> getTag() {
        return this.tag;
    }

    public int hashCode() {
        List<Nav> list = this.nav;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Tag> list2 = this.tag;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "NavEntity(nav=" + this.nav + ", tag=" + this.tag + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        List<Nav> list = this.nav;
        parcel.writeInt(list.size());
        for (Nav nav : list) {
            nav.writeToParcel(parcel, 0);
        }
        List<Tag> list2 = this.tag;
        parcel.writeInt(list2.size());
        for (Tag tag : list2) {
            tag.writeToParcel(parcel, 0);
        }
    }
}
