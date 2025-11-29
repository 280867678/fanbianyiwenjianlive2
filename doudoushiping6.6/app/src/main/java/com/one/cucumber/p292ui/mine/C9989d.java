package com.one.cucumber.p292ui.mine;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.one.cucumber.C8614a;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.download.PayDownloadEvent;
import com.one.cucumber.p292ui.search.SearchItemFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.video.C10833i;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import jaygoo.library.m3u8downloader.C18702e;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.http.RequestParams;
import org.xutils.p602db.converter.ColumnConverterFactory;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.ui.mine.d */
/* loaded from: classes4.dex */
public final class C9989d {

    /* renamed from: a */
    public static final String f33597a = C10723w.m36016g().getAbsolutePath() + "/";

    /* renamed from: b */
    public static final String f33598b = C10723w.m36009l().getAbsolutePath() + "/";

    /* renamed from: d */
    private static volatile C9989d f33599d = null;

    /* renamed from: e */
    private static final int f33600e = 1;

    /* renamed from: j */
    private static final int f33601j = 2;

    /* renamed from: g */
    private final Executor f33604g = new PriorityExecutor(1, true);

    /* renamed from: c */
    public List<C9988c> f33602c = new ArrayList();

    /* renamed from: h */
    private final ConcurrentHashMap<C9988c, C9987b> f33605h = new ConcurrentHashMap<>(5);

    /* renamed from: i */
    private final ConcurrentHashMap<C9988c, C9993h> f33606i = new ConcurrentHashMap<>(5);

    /* renamed from: f */
    private final DbManager f33603f = C21620x.getDb(C8614a.f27783c);

    static {
        ColumnConverterFactory.registerColumnConverter(DownloadState.class, new C9990e());
    }

    private C9989d() {
        try {
            List<C9988c> findAll = this.f33603f.selector(C9988c.class).findAll();
            if (findAll != null) {
                for (C9988c cVar : findAll) {
                    if (cVar.getState().value() < DownloadState.FINISHED.value()) {
                        cVar.setState(DownloadState.STOPPED);
                    }
                    if (cVar.getState() != DownloadState.FINISHED) {
                        this.f33602c.add(cVar);
                    }
                }
            }
        } catch (DbException e) {
            C10624ag.m36653d(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static C9989d m38529a() {
        if (f33599d == null) {
            synchronized (C9989d.class) {
                if (f33599d == null) {
                    f33599d = new C9989d();
                }
            }
        }
        return f33599d;
    }

    /* renamed from: a */
    public void m38527a(C9988c cVar) throws DbException {
        this.f33603f.update(cVar, new String[0]);
        EventBus.getDefault().post(new PayDownloadEvent(cVar));
    }

    /* renamed from: b */
    public int m38517b() {
        return this.f33602c.size();
    }

    /* renamed from: a */
    public C9988c m38528a(int i) {
        return this.f33602c.get(i);
    }

    /* renamed from: a */
    public void m38523a(String str, int i, int i2, String str2, long j, String str3, String str4, int i3, String str5) {
        m38522a(str, i, i2, str2, j, str3, str4, i3, str5, true);
    }

    /* renamed from: b */
    public void m38515b(String str, int i, int i2, String str2, long j, String str3, String str4, int i3, String str5) {
        m38524a(str, i, i2, str2, j, str3, str4, i3, 0, str5, true, true);
    }

    /* renamed from: a */
    public void m38525a(String str, int i, int i2, String str2, long j, String str3, String str4, int i3, int i4, String str5) {
        m38524a(str, i, i2, str2, j, str3, str4, i3, i4, str5, true, false);
    }

    /* renamed from: a */
    public void m38522a(String str, int i, int i2, String str2, long j, String str3, String str4, int i3, String str5, boolean z) {
        m38524a(str, i, i2, str2, j, str3, str4, i3, 0, str5, z, false);
    }

    /* renamed from: a */
    public void m38524a(String str, int i, int i2, String str2, long j, String str3, String str4, int i3, int i4, String str5, boolean z, boolean z2) {
        String str6;
        if (C10833i.m35636b(str3)) {
            str6 = str + ".m3u8";
        } else if (C10833i.m35635c(str3)) {
            str6 = str + ".mp4";
        } else {
            C10650ay.m36467a("URL错误");
            return;
        }
        String str7 = str6;
        if (z) {
            C10650ay.m36467a("即将缓存");
        }
        String str8 = str + "." + MimeTypeMap.getFileExtensionFromUrl(str2);
        if (C10833i.m35636b(str3)) {
            String a = C10712p.m36121a(str3, i);
            if (TextUtils.isEmpty(a)) {
                int a2 = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(str3));
                a = C8915i.m41417a(a2) + str3;
                C10624ag.m36660a("downloadM3u8", "startDownload,TextUtils.isEmpty(firstDownloadUrl)=" + a);
            } else {
                C10624ag.m36660a("downloadM3u8", "startDownload,!TextUtils.isEmpty(firstDownloadUrl)=" + a);
            }
            try {
                m38520a(str3, str4, i, i2, false, str2, j, str7, C18702e.m14791a().m14775e(a), f33598b + str8, true, false, i3, i4, str5, null, z2);
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public C9988c m38514c() {
        for (int i = 0; i < this.f33602c.size(); i++) {
            if (this.f33602c.get(i).getState() == DownloadState.PREPARE && C10833i.m35636b(this.f33602c.get(i).getUrl())) {
                return this.f33602c.get(i);
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m38526a(AbstractC9991f fVar) {
        C9988c c;
        if (m38512d() && (c = m38514c()) != null) {
            try {
                m38529a().m38520a(c.getUrl(), c.getEncryKey(), (int) c.getDownloadId(), c.getDownId(), c.isChecked(), c.getCover(), c.getFileLength(), c.getLabel(), c.getFileSavePath(), c.getCoverFileSavePath(), c.isAutoResume(), c.isAutoRename(), c.getVipFlag(), c.getPayFlag(), c.getMins(), fVar, c.isSquareVideo());
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public boolean m38512d() {
        int i = 0;
        for (int i2 = 0; i2 < this.f33602c.size(); i2++) {
            if (this.f33602c.get(i2).getState() == DownloadState.STARTED || this.f33602c.get(i2).getState() == DownloadState.WAITING) {
                i++;
            }
        }
        return i < 2;
    }

    /* renamed from: a */
    public synchronized void m38520a(String str, String str2, int i, int i2, boolean z, String str3, long j, String str4, String str5, String str6, boolean z2, boolean z3, int i3, int i4, String str7, AbstractC9991f fVar, boolean z4) throws DbException {
        m38518a(false, str, str2, i, i2, z, str3, j, str4, str5, str6, z3, z3, i3, i4, str7, fVar, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea A[Catch: all -> 0x0234, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0173 A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017a A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0180 A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018b A[Catch: all -> 0x0234, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d6 A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021c A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022d A[Catch: all -> 0x0234, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x002a, B:7:0x0058, B:8:0x0076, B:10:0x00ba, B:12:0x00cd, B:15:0x00d6, B:17:0x00de, B:23:0x00ea, B:24:0x0168, B:26:0x0173, B:28:0x017a, B:29:0x0180, B:30:0x0183, B:32:0x018b, B:34:0x0198, B:35:0x01a4, B:36:0x01ce, B:38:0x01d6, B:39:0x0214, B:41:0x021c, B:42:0x022d), top: B:48:0x0009 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m38518a(boolean r14, java.lang.String r15, java.lang.String r16, int r17, int r18, boolean r19, java.lang.String r20, long r21, java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, boolean r27, int r28, int r29, java.lang.String r30, com.one.cucumber.p292ui.mine.AbstractC9991f r31, boolean r32) throws org.xutils.p603ex.DbException {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.mine.C9989d.m38518a(boolean, java.lang.String, java.lang.String, int, int, boolean, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, int, java.lang.String, com.one.cucumber.ui.mine.f, boolean):void");
    }

    /* renamed from: a */
    public synchronized void m38521a(String str, int i, String str2, String str3, String str4, String str5, boolean z, boolean z2, AbstractC9991f fVar) throws DbException {
        C9987b bVar;
        String absolutePath = new File(str4).getAbsolutePath();
        C9988c cVar = (C9988c) this.f33603f.selector(C9988c.class).where(SearchItemFragment.f33956c, "=", str3).and("fileSavePath", "=", absolutePath).and("coverFileSavePath", "=", new File(str5).getAbsolutePath()).and(TransferTable.f7661e, "!=", DownloadState.FINISHED).findFirst();
        if (!(cVar == null || (bVar = this.f33605h.get(cVar)) == null)) {
            if (fVar == null) {
                fVar = new C9986a(null, cVar);
            }
            if (!bVar.switchViewHolder(fVar)) {
                bVar.cancel();
            } else {
                return;
            }
        }
        if (cVar == null) {
            cVar = new C9988c();
            cVar.setUrl(str);
            cVar.setDownloadId(i);
            cVar.setCover(str2);
            cVar.setAutoRename(z2);
            cVar.setAutoResume(z);
            cVar.setLabel(str3);
            cVar.setFileSavePath(absolutePath);
            cVar.setCoverFileSavePath(str5);
            this.f33603f.saveBindingId(cVar);
        }
        if (fVar == null) {
            fVar = new C9986a(null, cVar);
        } else {
            fVar.mo38509a(cVar);
        }
        C9987b bVar2 = new C9987b(fVar);
        bVar2.setDownloadManager(this);
        bVar2.switchViewHolder(fVar);
        int a = C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(str));
        RequestParams requestParams = new RequestParams(C8915i.m41417a(a) + str);
        requestParams.setAutoResume(cVar.isAutoResume());
        requestParams.setAutoRename(cVar.isAutoRename());
        requestParams.setSaveFilePath(cVar.getFileSavePath());
        requestParams.setExecutor(this.f33604g);
        requestParams.setCancelFast(true);
        bVar2.setCancelable(C21620x.http().get(requestParams, bVar2));
        this.f33605h.put(cVar, bVar2);
        if (cVar.getImgState() != DownloadState.FINISHED) {
            C9986a aVar = new C9986a(null, cVar);
            C9992g gVar = new C9992g(aVar);
            gVar.setDownloadManager(this);
            gVar.switchViewHolder(aVar);
            RequestParams requestParams2 = new RequestParams(str2);
            requestParams2.setAutoResume(cVar.isAutoResume());
            requestParams2.setAutoRename(cVar.isAutoRename());
            requestParams2.setSaveFilePath(cVar.getCoverFileSavePath());
            requestParams2.setExecutor(this.f33604g);
            requestParams2.setCancelFast(true);
            gVar.setCancelable(C21620x.http().get(requestParams2, gVar));
        }
        if (this.f33602c.contains(cVar)) {
            int indexOf = this.f33602c.indexOf(cVar);
            this.f33602c.remove(cVar);
            this.f33602c.add(indexOf, cVar);
        } else {
            this.f33602c.add(cVar);
        }
    }

    /* renamed from: b */
    public void m38516b(C9988c cVar) {
        C9987b bVar = this.f33605h.get(cVar);
        if (bVar != null) {
            bVar.cancel();
        }
    }

    /* renamed from: a */
    public void m38519a(List<C9988c> list) throws DbException {
        for (int i = 0; i < list.size(); i++) {
            this.f33603f.delete(list.get(i));
            if (C10833i.m35636b(list.get(i).getUrl())) {
                C18702e.m14791a().m14781b(list.get(i).getUrl());
            } else {
                m38516b(list.get(i));
            }
        }
        this.f33602c.removeAll(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            EventBus.getDefault().post(new PayDownloadEvent(list.get(i2)));
        }
    }

    /* renamed from: c */
    public void m38513c(C9988c cVar) throws DbException {
        if (!C10833i.m35636b(cVar.getUrl())) {
            m38516b(cVar);
        }
        this.f33602c.remove(cVar);
        EventBus.getDefault().post(new PayDownloadEvent(cVar));
    }
}
