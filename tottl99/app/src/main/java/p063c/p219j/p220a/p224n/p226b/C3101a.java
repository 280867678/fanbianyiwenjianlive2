package p063c.p219j.p220a.p224n.p226b;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6458aq;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p226b.p227b.C3104a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3105b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p235b.C3116a;

/* renamed from: c.j.a.n.b.a */
/* loaded from: classes.dex */
public class C3101a {

    /* renamed from: a */
    public static C3101a f13074a;

    /* renamed from: c */
    public boolean f13076c = true;

    /* renamed from: b */
    public C3104a f13075b = new C3104a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.n.b.a$a */
    /* loaded from: classes.dex */
    public class RunnableC3102a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f13077a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3103b f13078b;

        RunnableC3102a(Context context, AbstractC3103b abstractC3103b) {
            this.f13077a = context;
            this.f13078b = abstractC3103b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3101a.this.f13075b.mo10526c();
            C3101a.this.m14722f(this.f13077a);
            AbstractC3103b abstractC3103b = this.f13078b;
            if (abstractC3103b != null) {
                abstractC3103b.mo10524a();
            }
        }
    }

    /* renamed from: c.j.a.n.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3103b {
        /* renamed from: a */
        void mo10524a();
    }

    private C3101a() {
    }

    /* renamed from: e */
    public static C3101a m14721e() {
        if (f13074a == null) {
            synchronized (C3101a.class) {
                if (f13074a == null) {
                    f13074a = new C3101a();
                }
            }
        }
        return f13074a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015f, code lost:
        if (r7 >= p063c.p219j.p220a.p232p.C3114a.f13111b) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0234 A[ADDED_TO_REGION, EDGE_INSN: B:38:0x0234->B:35:0x0234 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fd  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m14722f(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        File file;
        C3106c c3106c;
        File parentFile;
        if (C3114a.f13120k.size() > C3114a.f13113d) {
            throw new RuntimeException("AlbumBuilder: 默认勾选的图片张数不能大于设置的选择数！|默认勾选张数：" + C3114a.f13120k.size() + "|设置的选择数：" + C3114a.f13113d);
        }
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr = {String.valueOf(1), String.valueOf(3)};
        if (C3114a.m14768f()) {
            strArr = new String[]{String.valueOf(3)};
        }
        String[] strArr2 = strArr;
        ContentResolver contentResolver = context.getContentResolver();
        int i9 = Build.VERSION.SDK_INT;
        Cursor query = contentResolver.query(contentUri, i9 >= 16 ? new String[]{C6458aq.f24123d, "_data", "_display_name", "date_modified", "mime_type", "width", "height", "_size", "duration"} : new String[]{C6458aq.f24123d, "_data", "_display_name", "date_modified", "mime_type", "_size", "duration"}, "(media_type=? OR media_type=?) AND _size>0", strArr2, "date_modified DESC");
        if (query == null || !query.moveToFirst()) {
            return;
        }
        String mo10519c = mo10519c(context);
        String string = context.getString(C3094j.f12979l);
        int columnIndex = query.getColumnIndex(C6458aq.f24123d);
        int columnIndex2 = query.getColumnIndex("_data");
        int columnIndex3 = query.getColumnIndex("_display_name");
        int columnIndex4 = query.getColumnIndex("date_modified");
        int columnIndex5 = query.getColumnIndex("mime_type");
        int columnIndex6 = query.getColumnIndex("_size");
        int columnIndex7 = query.getColumnIndex("duration");
        if (i9 >= 16) {
            i = query.getColumnIndex("width");
            i2 = query.getColumnIndex("height");
        } else {
            i = 0;
            i2 = 0;
        }
        while (true) {
            String string2 = query.getString(columnIndex);
            String string3 = query.getString(columnIndex2);
            String string4 = query.getString(columnIndex3);
            long j = query.getLong(columnIndex4);
            String string5 = query.getString(columnIndex5);
            long j2 = query.getLong(columnIndex6);
            long j3 = query.getLong(columnIndex7);
            if (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string5)) {
                i3 = i;
                i4 = columnIndex;
                i5 = columnIndex2;
            } else {
                i4 = columnIndex;
                boolean contains = string5.contains("video");
                i5 = columnIndex2;
                Uri withAppendedPath = Uri.withAppendedPath(contains ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, string2);
                if ((!C3114a.m14768f() || contains) && ((C3114a.f13130u.isEmpty() || C3114a.m14767e(string5)) && ((C3114a.f13131v || (!string3.endsWith("gif") && !string5.endsWith("gif"))) && ((C3114a.f13132w || !contains) && j2 >= C3114a.f13112c && (!contains || (j3 > C3114a.f13134y && j3 < C3114a.f13135z)))))) {
                    if (!contains) {
                        i6 = columnIndex3;
                        if (Build.VERSION.SDK_INT >= 16) {
                            int i10 = query.getInt(i);
                            int i11 = query.getInt(i2);
                            if (i10 <= 0 || i11 <= 0) {
                                i3 = i;
                            } else {
                                i3 = i;
                                if (i10 >= C3114a.f13110a) {
                                }
                                if (!query.moveToNext() || !this.f13076c) {
                                    break;
                                }
                                columnIndex = i4;
                                columnIndex2 = i5;
                                columnIndex3 = i6;
                                i = i3;
                            }
                            i8 = i11;
                            i7 = i10;
                            file = new File(string3);
                            if (file.exists() && file.isFile()) {
                                c3106c = new C3106c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                                if (!C3114a.f13120k.isEmpty()) {
                                    Iterator<C3106c> it = C3114a.f13120k.iterator();
                                    while (it.hasNext()) {
                                        if (string3.equals(it.next().f13089c)) {
                                            c3106c.f13097k = C3114a.f13124o;
                                            C3113a.m14749a(c3106c);
                                        }
                                    }
                                }
                                if (this.f13075b.mo10529f()) {
                                    this.f13075b.mo10525b(mo10519c, "", string3, withAppendedPath);
                                }
                                this.f13075b.mo10528e(mo10519c).mo10531b(c3106c);
                                if (C3114a.f13132w && contains && !string.equals(mo10519c)) {
                                    this.f13075b.mo10525b(string, "", string3, withAppendedPath);
                                    this.f13075b.mo10528e(string).mo10531b(c3106c);
                                }
                                parentFile = new File(string3).getParentFile();
                                if (parentFile != null) {
                                    String absolutePath = parentFile.getAbsolutePath();
                                    String m14771a = C3116a.m14771a(absolutePath);
                                    this.f13075b.mo10525b(m14771a, absolutePath, string3, withAppendedPath);
                                    this.f13075b.mo10528e(m14771a).mo10531b(c3106c);
                                }
                            }
                            if (!query.moveToNext()) {
                                break;
                            }
                            break;
                        }
                        i3 = i;
                    } else {
                        i3 = i;
                        i6 = columnIndex3;
                    }
                    i7 = 0;
                    i8 = 0;
                    file = new File(string3);
                    if (file.exists()) {
                        c3106c = new C3106c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                        if (!C3114a.f13120k.isEmpty()) {
                        }
                        if (this.f13075b.mo10529f()) {
                        }
                        this.f13075b.mo10528e(mo10519c).mo10531b(c3106c);
                        if (C3114a.f13132w) {
                            this.f13075b.mo10525b(string, "", string3, withAppendedPath);
                            this.f13075b.mo10528e(string).mo10531b(c3106c);
                        }
                        parentFile = new File(string3).getParentFile();
                        if (parentFile != null) {
                        }
                    }
                    if (!query.moveToNext()) {
                    }
                } else {
                    i3 = i;
                }
            }
            i6 = columnIndex3;
            if (!query.moveToNext()) {
            }
        }
        query.close();
    }

    /* renamed from: b */
    public ArrayList<C3105b> mo10518b() {
        return this.f13075b.f13080a;
    }

    /* renamed from: c */
    public String mo10519c(Context context) {
        int i;
        String string = context.getString(C3094j.f12978k);
        if (C3114a.m14768f()) {
            i = C3094j.f12979l;
        } else if (C3114a.f13132w) {
            return string;
        } else {
            i = C3094j.f12977j;
        }
        return context.getString(i);
    }

    /* renamed from: d */
    public ArrayList<C3106c> mo10520d(int i) {
        return this.f13075b.mo10527d(i).f13086e;
    }

    /* renamed from: g */
    public void mo10521g(Context context, AbstractC3103b abstractC3103b) {
        this.f13076c = true;
        new Thread(new RunnableC3102a(context, abstractC3103b)).start();
    }

    /* renamed from: h */
    public void mo10522h() {
        this.f13076c = false;
    }
}
