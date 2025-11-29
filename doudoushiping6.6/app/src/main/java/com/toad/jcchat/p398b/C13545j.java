package com.toad.jcchat.p398b;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import co.tinode.tinodesdk.ACache;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.advancedluban.Luban;
import co.tinode.tinodesdk.basic.advancedluban.OnCompressListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.VCard;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.rtmp.TXLivePushConfig;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.view.AbstractC13956k;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.chat.p478a.AbstractC18766a;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.j */
/* loaded from: classes5.dex */
public class C13545j extends ComTopic.ComListener<VxCard> implements AbstractC13506ad {

    /* renamed from: b */
    Context f47204b;

    /* renamed from: c */
    AbstractC13956k f47205c;

    /* renamed from: d */
    Topic f47206d;

    /* renamed from: e */
    List<AsyncTask> f47207e;

    /* renamed from: k */
    private long f47213k;

    /* renamed from: g */
    private final String f47209g = C13545j.class.getName();

    /* renamed from: h */
    private Timer f47210h = null;

    /* renamed from: i */
    private boolean f47211i = false;

    /* renamed from: j */
    private boolean f47212j = true;

    /* renamed from: f */
    int f47208f = -1;

    /* renamed from: a */
    AbstractC18766a f47203a = new C18767b();

    public C13545j(Context context, AbstractC13956k kVar, Topic topic, long j) {
        this.f47206d = null;
        this.f47213k = -1L;
        this.f47204b = context;
        this.f47205c = kVar;
        this.f47206d = topic;
        this.f47213k = j;
    }

    /* renamed from: a */
    private Drafty m25993a(String str, String str2, String str3, long j, byte[] bArr) {
        Drafty drafty = new Drafty();
        drafty.attachFile(str, bArr, str2, str3, j, 400, 300);
        return drafty;
    }

    /* renamed from: a */
    private Drafty m25992a(String str, byte[] bArr, int i, int i2, String str2) {
        Drafty parseOrder = Drafty.parseOrder("", 1, ConstantUtils.PLACEHOLDER_STR_ONE);
        parseOrder.insertImage(0, str, bArr, i, i2, str2);
        return parseOrder;
    }

    /* renamed from: a */
    public String m26001a(int i) {
        if (i < 1) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("*");
        }
        return stringBuffer.toString();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo26002a() {
        Topic topic = this.f47206d;
        if (topic != null) {
            if (!topic.isChatSystemType()) {
                if (this.f47206d.isChatWorldType()) {
                    this.f47205c.mo25576g();
                    this.f47205c.mo25575h();
                    this.f47206d.setListener(this);
                    m25978j();
                    m25990b();
                    return;
                } else if (!this.f47206d.isGrpType() && !this.f47206d.isChatType()) {
                    return;
                }
            }
            this.f47205c.mo25576g();
            this.f47205c.mo25575h();
            this.f47206d.setListener(this);
            m25978j();
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo26000a(final int i, String str, final int i2, int i3, final StoredMessage storedMessage) {
        File file = new File(str);
        if (this.f47204b == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f47204b, new File(str)).putGear(i3).setMaxSize(140).setMaxWidth(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE).setMaxHeight(800).launch(new OnCompressListener() { // from class: com.toad.jcchat.b.j.10
                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onError(Throwable th) {
                    Log.e("luban", "onError" + th.toString());
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onStart() {
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onSuccess(final File file2) {
                    int i4;
                    int i5 = ((file2.length() / 1024) > 140L ? 1 : ((file2.length() / 1024) == 140L ? 0 : -1));
                    if (i5 <= 0 || (i4 = i2) >= 4) {
                        if (i2 <= 3 || i5 <= 0) {
                            new AsyncTask<Object, Object, Object>() { // from class: com.toad.jcchat.b.j.10.1
                                @Override // android.os.AsyncTask
                                protected Object doInBackground(Object[] objArr) {
                                    C13545j.this.m25998a(Uri.fromFile(file2), storedMessage);
                                    return null;
                                }
                            }.execute(new Object[0]);
                        } else {
                            JCCoreApplication.showJcToast("文件超出最大限制");
                        }
                    } else if (i4 == 1) {
                        C13545j.this.mo26000a(i, file2.getPath(), i2 + 1, 1, storedMessage);
                    } else {
                        C13545j.this.mo26000a(i, file2.getPath(), i2 + 1, 4, storedMessage);
                    }
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo25999a(long j) {
        this.f47213k = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1 A[Catch: Exception -> 0x00dd, TryCatch #1 {Exception -> 0x00dd, blocks: (B:13:0x0024, B:15:0x0042, B:17:0x0059, B:18:0x006c, B:20:0x0073, B:21:0x0077, B:23:0x009a, B:24:0x00a1, B:27:0x00c1, B:28:0x00c5, B:30:0x00ca, B:32:0x00d1, B:33:0x00d4, B:25:0x00b1), top: B:39:0x0024, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25998a(android.net.Uri r12, co.tinode.tinodesdk.p041db.StoredMessage r13) {
        /*
            r11 = this;
            co.tinode.tinodesdk.db.BaseDb r0 = co.tinode.tinodesdk.p041db.BaseDb.getInstance()
            co.tinode.tinodesdk.db.SqlStore r0 = r0.getStore()
            android.content.Context r1 = r11.f47204b
            if (r1 == 0) goto Le2
            co.tinode.tinodesdk.Topic r1 = r11.f47206d
            if (r1 == 0) goto Le2
            boolean r1 = r1.isAttached()
            if (r1 == 0) goto Le2
            if (r0 == 0) goto Le2
            boolean r1 = r0.isReady()
            if (r1 == 0) goto Le2
            co.tinode.tinodesdk.Topic r1 = r11.f47206d
            if (r1 != 0) goto L24
            goto Le2
        L24:
            android.content.Context r1 = r11.f47204b     // Catch: java.lang.Exception -> Ldd
            android.os.Bundle r1 = co.tinode.tinodesdk.JCCoreInterface.getFileDetails(r1, r12)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r2 = "name"
            java.lang.String r8 = r1.getString(r2)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r2 = "size"
            long r2 = r1.getLong(r2)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r4 = "mime"
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Exception -> Ldd
            r5 = 0
            int r1 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r1 != 0) goto L59
            java.lang.String r13 = r11.f47209g     // Catch: java.lang.Exception -> Ldd
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldd
            r0.<init>()     // Catch: java.lang.Exception -> Ldd
            java.lang.String r1 = "File size is zero "
            r0.append(r1)     // Catch: java.lang.Exception -> Ldd
            r0.append(r12)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r12 = r0.toString()     // Catch: java.lang.Exception -> Ldd
            android.util.Log.d(r13, r12)     // Catch: java.lang.Exception -> Ldd
            return
        L59:
            android.content.Context r1 = r11.f47204b     // Catch: java.lang.Exception -> Ldd
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> Ldd
            java.io.InputStream r12 = r1.openInputStream(r12)     // Catch: java.lang.Exception -> Ldd
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> Ldd
            r1.<init>()     // Catch: java.lang.Exception -> Ldd
            r2 = 16384(0x4000, float:2.2959E-41)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> Ldd
        L6c:
            int r3 = r12.read(r2)     // Catch: java.lang.Exception -> Ldd
            r9 = 0
            if (r3 <= 0) goto L77
            r1.write(r2, r9, r3)     // Catch: java.lang.Exception -> Ldd
            goto L6c
        L77:
            byte[] r5 = r1.toByteArray()     // Catch: java.lang.Exception -> Ldd
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> Ldd
            r2.<init>()     // Catch: java.lang.Exception -> Ldd
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: java.lang.Exception -> Ldd
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> Ldd
            r3.<init>(r5)     // Catch: java.lang.Exception -> Ldd
            r10 = 0
            android.graphics.BitmapFactory.decodeStream(r3, r10, r2)     // Catch: java.lang.Exception -> Ldd
            r3.close()     // Catch: java.lang.Exception -> Ldd
            int r6 = r2.outWidth     // Catch: java.lang.Exception -> Ldd
            int r7 = r2.outHeight     // Catch: java.lang.Exception -> Ldd
            r3 = r11
            co.tinode.tinodesdk.model.Drafty r2 = r3.m25992a(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Ldd
            if (r13 == 0) goto La1
            java.util.Map r13 = co.tinode.tinodesdk.media.SpanFormatter.parseReply(r13)     // Catch: java.lang.Exception -> Ldd
            r2.attachEnt(r13)     // Catch: java.lang.Exception -> Ldd
        La1:
            co.tinode.tinodesdk.Topic r13 = r11.f47206d     // Catch: java.lang.Exception -> Ldd
            long r3 = r0.msgDraft(r13, r2)     // Catch: java.lang.Exception -> Ldd
            co.tinode.tinodesdk.Topic r13 = r11.f47206d     // Catch: java.lang.Exception -> Ldd
            r0.msgReady(r13, r3, r10)     // Catch: java.lang.Exception -> Ldd
            com.toad.jcchat.view.k r13 = r11.f47205c     // Catch: java.lang.Exception -> Ldd
            r13.mo25580b(r3)     // Catch: java.lang.Exception -> Ldd
            co.tinode.tinodesdk.Topic r13 = r11.f47206d     // Catch: java.lang.Exception -> Lc0 co.tinode.tinodesdk.NotConnectedException -> Lc9
            co.tinode.tinodesdk.PromisedReply r13 = r13.syncOne(r3, r9)     // Catch: java.lang.Exception -> Lc0 co.tinode.tinodesdk.NotConnectedException -> Lc9
            com.toad.jcchat.b.j$13 r0 = new com.toad.jcchat.b.j$13     // Catch: java.lang.Exception -> Lc0 co.tinode.tinodesdk.NotConnectedException -> Lc9
            r0.<init>()     // Catch: java.lang.Exception -> Lc0 co.tinode.tinodesdk.NotConnectedException -> Lc9
            r13.thenApply(r0)     // Catch: java.lang.Exception -> Lc0 co.tinode.tinodesdk.NotConnectedException -> Lc9
            goto Lcf
        Lc0:
            r13 = move-exception
            java.lang.String r0 = r11.f47209g     // Catch: java.lang.Exception -> Ldd
            java.lang.String r2 = "sendMessage -- Exception"
        Lc5:
            android.util.Log.d(r0, r2, r13)     // Catch: java.lang.Exception -> Ldd
            goto Lcf
        Lc9:
            r13 = move-exception
            java.lang.String r0 = r11.f47209g     // Catch: java.lang.Exception -> Ldd
            java.lang.String r2 = "sendMessage -- NotConnectedException"
            goto Lc5
        Lcf:
            if (r12 == 0) goto Ld4
            r12.close()     // Catch: java.lang.Exception -> Ldd
        Ld4:
            r1.close()     // Catch: java.lang.Exception -> Ldd
            com.toad.jcchat.view.k r12 = r11.f47205c     // Catch: java.lang.Exception -> Ldd
            r12.mo25578c(r3)     // Catch: java.lang.Exception -> Ldd
            goto Le1
        Ldd:
            r12 = move-exception
            r12.printStackTrace()
        Le1:
            return
        Le2:
            java.lang.String r12 = "操作失败，网络或服务器异常"
            co.tinode.tinodesdk.JCCoreApplication.showJcToast(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.p398b.C13545j.m25998a(android.net.Uri, co.tinode.tinodesdk.db.StoredMessage):void");
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo25997a(AsyncTask asyncTask) {
        if (this.f47207e == null) {
            this.f47207e = new ArrayList();
        }
        this.f47207e.add(asyncTask);
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo25996a(final StoredMessage storedMessage, final String str) {
        new AsyncTask<Object, Object, Object>() { // from class: com.toad.jcchat.b.j.7
            @Override // android.os.AsyncTask
            protected Object doInBackground(Object[] objArr) {
                C13545j.this.m25987b(storedMessage, str);
                return null;
            }
        }.execute(new Object[0]);
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo25995a(String str) {
        List<String> g;
        SqlStore store = BaseDb.getInstance().getStore();
        if (!(this.f47206d == null || store == null || !store.isReady())) {
            if (this.f47206d.isChatWorldType() && (g = C13472a.m26100a().m26052g()) != null && g.size() > 0) {
                for (String str2 : g) {
                    if (!JCCoreHttpInterface.isNull(str2)) {
                        str = str.replaceAll(str2, m26001a(str2.length()));
                    } else {
                        return;
                    }
                }
            }
            final Drafty parseChat = Drafty.parseChat(1, str);
            final long msgDraft = store.msgDraft(this.f47206d, parseChat);
            this.f47205c.mo25580b(msgDraft);
            store.msgReady(this.f47206d, msgDraft, null);
            this.f47206d.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.9
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Map<String, Object> map;
                    MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                    if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                        if (obj instanceof Integer) {
                            C13545j.this.f47206d.setContent(((Integer) obj).intValue(), parseChat);
                            C13545j.this.f47206d.setMsgTime(serverMessage.ctrl.f3985ts);
                            C13472a.m26100a().m26099a(1);
                        }
                    }
                    C13545j.this.f47205c.mo25578c(msgDraft);
                    return null;
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:16|(5:126|17|18|19|(3:130|20|21))|(20:116|23|(3:25|122|26)(3:29|(2:31|32)(1:33)|34)|(1:36)(1:37)|(1:39)|121|(1:(20:119|57|58|59|124|60|128|61|79|80|(1:82)|83|(2:117|85)(1:88)|(1:90)(1:91)|92|(1:97)(1:96)|(5:99|(2:100|(1:102)(1:132))|103|(1:105)|106)(1:108)|107|109|(2:111|136)(1:134))(1:68))(2:69|70)|71|80|(0)|83|(0)(0)|(0)(0)|92|(1:94)|97|(0)(0)|107|109|(0)(0))(1:(2:43|(2:45|(2:47|(1:49)(1:50))(1:51))(1:52))(1:53))|54|121|(0)(0)|71|80|(0)|83|(0)(0)|(0)(0)|92|(0)|97|(0)(0)|107|109|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0114, code lost:
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0229 A[Catch: IOException -> 0x0176, TryCatch #1 {IOException -> 0x0176, blocks: (B:85:0x0164, B:90:0x017d, B:92:0x0186, B:94:0x01a2, B:99:0x01ad, B:100:0x01e0, B:102:0x01e6, B:103:0x01ea, B:105:0x0203, B:106:0x020a, B:107:0x0226, B:108:0x0229, B:109:0x0230, B:111:0x0235), top: B:117:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0235 A[Catch: IOException -> 0x0176, TRY_LEAVE, TryCatch #1 {IOException -> 0x0176, blocks: (B:85:0x0164, B:90:0x017d, B:92:0x0186, B:94:0x01a2, B:99:0x01ad, B:100:0x01e0, B:102:0x01e6, B:103:0x01ea, B:105:0x0203, B:106:0x020a, B:107:0x0226, B:108:0x0229, B:109:0x0230, B:111:0x0235), top: B:117:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d A[Catch: IOException -> 0x0176, TryCatch #1 {IOException -> 0x0176, blocks: (B:85:0x0164, B:90:0x017d, B:92:0x0186, B:94:0x01a2, B:99:0x01ad, B:100:0x01e0, B:102:0x01e6, B:103:0x01ea, B:105:0x0203, B:106:0x020a, B:107:0x0226, B:108:0x0229, B:109:0x0230, B:111:0x0235), top: B:117:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a2 A[Catch: IOException -> 0x0176, TryCatch #1 {IOException -> 0x0176, blocks: (B:85:0x0164, B:90:0x017d, B:92:0x0186, B:94:0x01a2, B:99:0x01ad, B:100:0x01e0, B:102:0x01e6, B:103:0x01ea, B:105:0x0203, B:106:0x020a, B:107:0x0226, B:108:0x0229, B:109:0x0230, B:111:0x0235), top: B:117:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ad A[Catch: IOException -> 0x0176, TryCatch #1 {IOException -> 0x0176, blocks: (B:85:0x0164, B:90:0x017d, B:92:0x0186, B:94:0x01a2, B:99:0x01ad, B:100:0x01e0, B:102:0x01e6, B:103:0x01ea, B:105:0x0203, B:106:0x020a, B:107:0x0226, B:108:0x0229, B:109:0x0230, B:111:0x0235), top: B:117:0x0164 }] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo25994a(java.lang.String r26, co.tinode.tinodesdk.p041db.StoredMessage r27) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jcchat.p398b.C13545j.mo25994a(java.lang.String, co.tinode.tinodesdk.db.StoredMessage):void");
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: a */
    public void mo25991a(Map<String, Object> map) {
    }

    /* renamed from: b */
    public void m25990b() {
        this.f47203a.mo14685b(new RequestCallback() { // from class: com.toad.jcchat.b.j.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13472a.m26100a().m26067a((List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<String>>() { // from class: com.toad.jcchat.b.j.1.1
                }.getType()));
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: b */
    public void mo25989b(int i) {
        if (this.f47208f != i) {
            this.f47208f = i;
            ACache aCache = ACache.get(this.f47204b);
            aCache.put("keyboardHeight", "" + i);
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: b */
    public void mo25988b(AsyncTask asyncTask) {
        List<AsyncTask> list = this.f47207e;
        if (list != null) {
            list.remove(asyncTask);
        }
    }

    /* renamed from: b */
    public void m25987b(StoredMessage storedMessage, String str) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (store != null && store.isReady()) {
            Map<String, Object> parseReply = SpanFormatter.parseReply(storedMessage);
            final Drafty parseChat = Drafty.parseChat(1, str);
            parseChat.attachEnt(parseReply);
            final long msgDraft = store.msgDraft(this.f47206d, parseChat);
            store.msgReady(this.f47206d, msgDraft, null);
            this.f47205c.mo25580b(msgDraft);
            this.f47206d.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.8
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Map<String, Object> map;
                    MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                    if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                        if (obj instanceof Integer) {
                            C13545j.this.f47206d.setContent(((Integer) obj).intValue(), parseChat);
                            C13545j.this.f47206d.setMsgTime(serverMessage.ctrl.f3985ts);
                            C13472a.m26100a().m26099a(1);
                        }
                    }
                    C13545j.this.f47205c.mo25578c(msgDraft);
                    return null;
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: b */
    public void mo25986b(String str) {
        Topic topic = this.f47206d;
        if (topic == null || !topic.isChatType()) {
            this.f47205c.mo25583a(-1, "");
            return;
        }
        VCard vCard = (VCard) this.f47206d.getPub();
        if (vCard == null) {
            this.f47205c.mo25583a(-1, "");
        } else {
            this.f47203a.mo14691a(str, JCCoreHttpInterface.isNull(vCard.appuid) ? 0 : Integer.parseInt(vCard.appuid), new RequestCallback() { // from class: com.toad.jcchat.b.j.6
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str2, ResponseBean responseBean) {
                    C13545j.this.f47205c.mo25583a(-1, str2);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    C13545j.this.f47205c.mo25583a(1, "举报成功");
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: c */
    public long mo25985c() {
        return this.f47213k;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: d */
    public Topic mo25984d() {
        return this.f47206d;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: e */
    public void mo25983e() {
        if (!this.f47212j) {
            m25978j();
        }
        Timer timer = this.f47210h;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.f47210h = timer2;
        timer2.schedule(new TimerTask() { // from class: com.toad.jcchat.b.j.14
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C13545j.this.m25979i();
            }
        }, C6676a.f21793f, C6676a.f21793f);
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: f */
    public void mo25982f() {
        Timer timer = this.f47210h;
        if (timer != null) {
            timer.cancel();
            this.f47210h = null;
        }
        m25979i();
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: g */
    public void mo25981g() {
        Topic topic = this.f47206d;
        if (topic != null) {
            topic.setListener(null);
        }
        C13472a.m26100a().m26085a((Topic) null);
        m25980h();
    }

    /* renamed from: h */
    public void m25980h() {
        if (this.f47206d != null && Cache.getTinode().isConnected() && Cache.getTinode().isAuthenticated()) {
            try {
                if (this.f47206d.isAttached()) {
                    this.f47206d.leave();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: i */
    public void m25979i() {
        Topic topic;
        if (this.f47211i && (topic = this.f47206d) != null) {
            topic.noteRead();
        }
    }

    /* renamed from: j */
    public void m25978j() {
        Topic topic = this.f47206d;
        if (topic != null && !topic.isAttached() && Cache.getTinode().isConnected()) {
            this.f47206d.cleanSendingkey();
            Topic topic2 = this.f47206d;
            topic2.subscribe(null, topic2.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.2
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    MsgServerCtrl msgServerCtrl;
                    if (serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304) {
                        C13545j.this.mo25977k();
                    } else {
                        Topic topic3 = C13545j.this.f47206d;
                        if (topic3 == null) {
                            return null;
                        }
                        topic3.reSubscribe();
                    }
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.3
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    Log.e("我失败了", "" + e);
                    return null;
                }
            });
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: k */
    public void mo25977k() {
        Topic topic = this.f47206d;
        if (topic == null) {
            this.f47205c.mo25577d();
        } else if (StoredTopic.isAllDataLoadedNotFirst(topic)) {
            try {
                this.f47206d.getMeta(this.f47206d.getMetaGetBuilder().withGetEarlierData(20).build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.4
                    /* renamed from: a */
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        C13545j.this.f47205c.mo25579c();
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.b.j.5
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) {
                        C13545j.this.f47205c.mo25577d();
                        return null;
                    }
                });
            } catch (Exception e) {
                this.f47205c.mo25577d();
                e.printStackTrace();
            }
        } else {
            this.f47205c.mo25577d();
        }
    }

    @Override // com.toad.jcchat.p398b.AbstractC13506ad
    /* renamed from: l */
    public int mo25976l() {
        int i = this.f47208f;
        if (i > 0) {
            return i;
        }
        String asString = ACache.get(this.f47204b).getAsString("keyboardHeight");
        if (JCCoreHttpInterface.isNull(asString)) {
            return -1;
        }
        try {
            return Integer.parseInt(asString);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onData(MsgServerData msgServerData) {
        super.onData(msgServerData);
        if (msgServerData != null) {
            this.f47205c.mo25582a(new StoredMessage(msgServerData));
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onInfo(MsgServerInfo msgServerInfo) {
        this.f47205c.mo25581a(msgServerInfo);
    }

    @Override // co.tinode.tinodesdk.ComTopic.ComListener, co.tinode.tinodesdk.Topic.JcTopicListener
    public void onMeta(MsgServerMeta<VxCard, PrivateType, VxCard, PrivateType> msgServerMeta) {
        super.onMeta(msgServerMeta);
        this.f47211i = true;
        Log.e("新的OnMeta", "" + msgServerMeta + ConstantUtils.PLACEHOLDER_STR_ONE + this.f47211i);
        m25978j();
        m25979i();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onPres(MsgServerPres msgServerPres) {
        Topic topic;
        super.onPres(msgServerPres);
        this.f47205c.mo25576g();
        if (msgServerPres.what.equals("topic-delete")) {
            this.f47205c.mo25574k();
        } else if (msgServerPres.what.equals("friend-delete") && (topic = this.f47206d) != null && topic.getName().equals(msgServerPres.src)) {
            this.f47205c.mo25573l();
        }
    }
}
