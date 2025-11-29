package co.tinode.tindroid.presenter;

import android.app.Activity;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.support.p014f.C0460a;
import android.util.Log;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.NotConnectedException;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Tinode;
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
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.fasterxml.jackson.core.C4767a;
import com.tencent.rtmp.TXLivePushConfig;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONException;
import p477jc.mall.p486d.C18983b;
import p477jc.mall.p487e.AbstractC18986c;
import p477jc.mall.p488f.AbstractC18997d;

/* loaded from: classes2.dex */
public class MessageAgentPresenterImpl extends ComTopic.ComListener<VxCard> implements AbstractC18986c {

    /* renamed from: b */
    public Activity f3885b;

    /* renamed from: c */
    public AbstractC18997d f3886c;

    /* renamed from: d */
    public Topic f3887d;

    /* renamed from: e */
    public JSONArray f3888e;

    /* renamed from: f */
    public Map<String, Object> f3889f;

    /* renamed from: g */
    public boolean f3890g;

    /* renamed from: m */
    public List<AsyncTask> f3896m;

    /* renamed from: a */
    public final String f3884a = MessageAgentPresenterImpl.class.getName();

    /* renamed from: h */
    public boolean f3891h = false;

    /* renamed from: i */
    public Timer f3892i = null;

    /* renamed from: j */
    public long f3893j = -1;

    /* renamed from: k */
    public long f3894k = -1;

    /* renamed from: l */
    public long f3895l = -1;

    /* renamed from: n */
    public Tinode.EventListener f3897n = new Tinode.EventListener() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.22
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onConnect(int i, String str, Map<String, Object> map) {
            super.onConnect(i, str, map);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDisconnect(boolean z, int i, String str) {
            super.onDisconnect(z, i, str);
            MessageAgentPresenterImpl.this.f3887d.setmAttached(false);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onLogin(int i, String str) {
            super.onLogin(i, str);
            MessageAgentPresenterImpl.this.m68502d();
        }
    };

    public MessageAgentPresenterImpl(Activity activity, AbstractC18997d dVar, String str) {
        this.f3887d = null;
        this.f3890g = false;
        this.f3885b = activity;
        this.f3886c = dVar;
        Topic jcAgentTopic = JCUIInterface.getInstance().getJcAgentTopic(str);
        this.f3887d = jcAgentTopic;
        jcAgentTopic.setListener(this);
        if (this.f3887d.isAttached()) {
            this.f3887d.leave();
        }
        new C18983b();
        this.f3890g = false;
    }

    /* renamed from: a */
    public void m68512a() {
        Topic topic;
        if (this.f3891h && (topic = this.f3887d) != null) {
            topic.noteRead();
        }
    }

    /* renamed from: a */
    public void m68511a(final int i, String str, final int i2, int i3, final StoredMessage storedMessage) {
        File file = new File(str);
        if (this.f3885b == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f3885b, file).putGear(i3).setMaxSize(140).setMaxWidth(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE).setMaxHeight(800).launch(new OnCompressListener() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.13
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
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.13.1
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    Topic topic;
                                    String str2;
                                    String str3;
                                    final MessageAgentPresenterImpl messageAgentPresenterImpl = MessageAgentPresenterImpl.this;
                                    Uri fromFile = Uri.fromFile(file2);
                                    StoredMessage storedMessage2 = storedMessage;
                                    if (messageAgentPresenterImpl != null) {
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (messageAgentPresenterImpl.f3885b == null || store == null || !store.isReady() || (topic = messageAgentPresenterImpl.f3887d) == null || !topic.isAttached()) {
                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        } else {
                                            try {
                                                Bundle fileDetails = JCCoreInterface.getFileDetails(messageAgentPresenterImpl.f3885b, fromFile);
                                                String string = fileDetails.getString("name");
                                                long j = fileDetails.getLong("size");
                                                String string2 = fileDetails.getString("mime");
                                                if (j == 0) {
                                                    String str4 = messageAgentPresenterImpl.f3884a;
                                                    Log.d(str4, "File size is zero " + fromFile);
                                                } else {
                                                    InputStream openInputStream = messageAgentPresenterImpl.f3885b.getContentResolver().openInputStream(fromFile);
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    byte[] bArr = new byte[16384];
                                                    while (true) {
                                                        int read = openInputStream.read(bArr);
                                                        if (read <= 0) {
                                                            break;
                                                        }
                                                        byteArrayOutputStream.write(bArr, 0, read);
                                                    }
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                                    BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                                                    byteArrayInputStream.close();
                                                    int i6 = options.outWidth;
                                                    int i7 = options.outHeight;
                                                    final Drafty parseFast = Drafty.parseFast(ConstantUtils.PLACEHOLDER_STR_ONE);
                                                    parseFast.setType(1);
                                                    parseFast.insertImage(0, string2, byteArray, i6, i7, string);
                                                    if (storedMessage2 != null) {
                                                        parseFast.attachEnt(SpanFormatter.parseReply(storedMessage2));
                                                    }
                                                    final long msgDraft = store.msgDraft(messageAgentPresenterImpl.f3887d, parseFast);
                                                    store.msgReady(messageAgentPresenterImpl.f3887d, msgDraft, null);
                                                    ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).m68546a(msgDraft);
                                                    try {
                                                        messageAgentPresenterImpl.f3887d.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.17
                                                            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                                Map<String, Object> map;
                                                                MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                                                                if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                                                                    Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                                                                    if (obj instanceof Integer) {
                                                                        MessageAgentPresenterImpl.this.f3887d.setContent(((Integer) obj).intValue(), parseFast);
                                                                        MessageAgentPresenterImpl.this.f3887d.setMsgTime(serverMessage.ctrl.f3985ts);
                                                                    }
                                                                }
                                                                ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68540b(msgDraft);
                                                                return null;
                                                            }
                                                        });
                                                    } catch (NotConnectedException e) {
                                                        e = e;
                                                        str2 = messageAgentPresenterImpl.f3884a;
                                                        str3 = "sendMessage -- NotConnectedException";
                                                        Log.d(str2, str3, e);
                                                        openInputStream.close();
                                                        ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).m68540b(msgDraft);
                                                        return null;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        str2 = messageAgentPresenterImpl.f3884a;
                                                        str3 = "sendMessage -- Exception";
                                                        Log.d(str2, str3, e);
                                                        openInputStream.close();
                                                        ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).m68540b(msgDraft);
                                                        return null;
                                                    }
                                                    openInputStream.close();
                                                    ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).m68540b(msgDraft);
                                                }
                                            } catch (Exception e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                        return null;
                                    }
                                    throw null;
                                }
                            }.execute(new Object[0]);
                        } else {
                            JCCoreApplication.showJcToast("文件超出最大限制");
                        }
                    } else if (i4 == 1) {
                        MessageAgentPresenterImpl.this.m68511a(i, file2.getPath(), i2 + 1, 1, storedMessage);
                    } else {
                        MessageAgentPresenterImpl.this.m68511a(i, file2.getPath(), i2 + 1, 4, storedMessage);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m68510a(long j, String str) {
        File file;
        int i;
        ExifInterface exifInterface;
        InputStream inputStream;
        try {
            try {
                file = new File(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (file.exists() && file.length() >= 1) {
                Uri fromFile = Uri.fromFile(file);
                Bundle fileDetails = JCCoreInterface.getFileDetails(this.f3885b, fromFile);
                fileDetails.getString("name");
                long j2 = fileDetails.getLong("size");
                fileDetails.getString("mime");
                if (j2 == 0) {
                    Log.d(this.f3884a, "File size is zero " + fromFile);
                } else {
                    SqlStore store = BaseDb.getInstance().getStore();
                    if (store != null && store.isReady()) {
                        store.msgDraftUpdate(this.f3887d, j, JCUIInterface.getInstance().parseDrafty4JCMessageForUploadPluginFast(15, null, fromFile.toString()));
                        ((MessageAgentActivity) this.f3886c).m68540b(j);
                        ContentResolver contentResolver = this.f3885b.getContentResolver();
                        try {
                            int i2 = fileDetails.getInt("orientation");
                            if (i2 == -1) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    inputStream = contentResolver.openInputStream(fromFile);
                                    exifInterface = new ExifInterface(inputStream);
                                } else {
                                    String string = fileDetails.getString("path");
                                    if (string != null) {
                                        exifInterface = new ExifInterface(string);
                                        inputStream = null;
                                    } else {
                                        inputStream = null;
                                        exifInterface = null;
                                    }
                                }
                                int attributeInt = exifInterface != null ? exifInterface.getAttributeInt(C0460a.f1921f, 0) : 0;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                i = attributeInt;
                            } else {
                                i = i2 != 0 ? i2 != 90 ? i2 != 180 ? i2 != 270 ? 0 : 8 : 3 : 6 : 1;
                            }
                            if (i == 0) {
                                Log.d(this.f3884a, "Unable to obtain image orientation");
                            } else if (i != 1) {
                                InputStream openInputStream = contentResolver.openInputStream(fromFile);
                                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, null);
                                openInputStream.close();
                                JCCoreInterface.rotateBitmap(decodeStream, i);
                            }
                        } catch (IOException e2) {
                            Log.w(this.f3884a, "Failed to obtain image orientation", e2);
                        }
                    }
                }
            }
            JCCoreApplication.showJcToast("文件不存在！");
        } finally {
            ((MessageAgentActivity) this.f3886c).m68540b(j);
        }
    }

    /* renamed from: a */
    public void m68509a(final long j, String str, final int i, int i2) {
        File file = new File(str);
        if (this.f3885b == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f3885b, new File(str)).putGear(i2).setMaxSize(140).setMaxWidth(1000).setMaxHeight(800).launch(new OnCompressListener() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.16
                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onError(Throwable th) {
                    Log.e("luban", "onError" + th.toString());
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onStart() {
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onSuccess(File file2) {
                    int i3;
                    int i4 = ((file2.length() / 1024) > 140L ? 1 : ((file2.length() / 1024) == 140L ? 0 : -1));
                    if (i4 <= 0 || (i3 = i) >= 4) {
                        if (i <= 3 || i4 <= 0) {
                            try {
                                if (MessageAgentPresenterImpl.this.f3887d != null && MessageAgentPresenterImpl.this.f3887d.isAttached()) {
                                    FileInputStream fileInputStream = new FileInputStream(file2);
                                    byte[] bArr = new byte[(int) file2.length()];
                                    fileInputStream.read(bArr);
                                    SqlStore store = BaseDb.getInstance().getStore();
                                    if (store != null && store.isReady()) {
                                        store.msgDraftUpdate(MessageAgentPresenterImpl.this.f3887d, j, JCUIInterface.getInstance().parseDrafty4JCMessageForUploadPlugin("", 15, C4767a.m54792a().encode(bArr), null));
                                        ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68540b(j);
                                    }
                                    fileInputStream.close();
                                    return;
                                }
                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            } catch (IOException e) {
                                e.printStackTrace();
                                ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68540b(j);
                            }
                        } else {
                            JCCoreApplication.showJcToast("文件超出最大限制");
                        }
                    } else if (i3 == 1) {
                        MessageAgentPresenterImpl.this.m68509a(j, file2.getPath(), i + 1, 1);
                    } else {
                        MessageAgentPresenterImpl.this.m68509a(j, file2.getPath(), i + 1, 4);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m68508a(AsyncTask asyncTask) {
        if (this.f3896m == null) {
            this.f3896m = new ArrayList();
        }
        this.f3896m.add(asyncTask);
    }

    /* renamed from: a */
    public void m68506a(String str) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (store != null && store.isReady()) {
            final Drafty parseOrder = Drafty.parseOrder("", 1, str);
            final long msgDraft = store.msgDraft(this.f3887d, parseOrder);
            store.msgReady(this.f3887d, msgDraft, null);
            ((MessageAgentActivity) this.f3886c).m68546a(msgDraft);
            this.f3887d.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.5
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Map<String, Object> map;
                    MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                    if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                        if (obj instanceof Integer) {
                            MessageAgentPresenterImpl.this.f3887d.setContent(((Integer) obj).intValue(), parseOrder);
                            MessageAgentPresenterImpl.this.f3887d.setMsgTime(serverMessage.ctrl.f3985ts);
                        }
                    }
                    ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68540b(msgDraft);
                    return null;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea A[Catch: IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x00f2, blocks: (B:22:0x0088, B:29:0x00a2, B:32:0x00ac, B:48:0x00cf, B:56:0x00ea), top: B:105:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:80:0x0193, B:81:0x01c6, B:83:0x01cc, B:84:0x01d0, B:86:0x01f4, B:87:0x01fb, B:88:0x021a, B:89:0x0222, B:91:0x0226, B:93:0x022b), top: B:103:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0188 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:80:0x0193, B:81:0x01c6, B:83:0x01cc, B:84:0x01d0, B:86:0x01f4, B:87:0x01fb, B:88:0x021a, B:89:0x0222, B:91:0x0226, B:93:0x022b), top: B:103:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0193 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:80:0x0193, B:81:0x01c6, B:83:0x01cc, B:84:0x01d0, B:86:0x01f4, B:87:0x01fb, B:88:0x021a, B:89:0x0222, B:91:0x0226, B:93:0x022b), top: B:103:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021a A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:80:0x0193, B:81:0x01c6, B:83:0x01cc, B:84:0x01d0, B:86:0x01f4, B:87:0x01fb, B:88:0x021a, B:89:0x0222, B:91:0x0226, B:93:0x022b), top: B:103:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022b A[Catch: IOException -> 0x0161, TRY_LEAVE, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:80:0x0193, B:81:0x01c6, B:83:0x01cc, B:84:0x01d0, B:86:0x01f4, B:87:0x01fb, B:88:0x021a, B:89:0x0222, B:91:0x0226, B:93:0x022b), top: B:103:0x014f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68505a(java.lang.String r28, co.tinode.tinodesdk.p041db.StoredMessage r29) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.m68505a(java.lang.String, co.tinode.tinodesdk.db.StoredMessage):void");
    }

    /* renamed from: b */
    public void m68504b() {
        Topic topic = this.f3887d;
        if (topic != null) {
            if (!StoredTopic.isAllDataLoaded(topic)) {
                try {
                    this.f3887d.getMeta(this.f3887d.getMetaGetBuilder().withGetEarlierData(20).build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.3
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                            ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68542a(false);
                            return null;
                        }
                    }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.4
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public PromisedReply<ServerMessage> onFailure(Exception exc) {
                            ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68542a(false);
                            return null;
                        }
                    });
                    return;
                } catch (Exception unused) {
                }
            }
            ((MessageAgentActivity) this.f3886c).m68542a(false);
        }
    }

    /* renamed from: c */
    public void m68503c() {
        if (this.f3887d != null) {
            ((MessageAgentActivity) this.f3886c).m68536e(1);
            JCCoreHttpInterface.getInstance().payBenefitFast(this.f3887d.getUserId(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.1
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68536e(2);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    try {
                        MessageAgentPresenterImpl.this.f3888e = responseBean.getSource().getJSONArray("data");
                        MessageAgentActivity messageAgentActivity = (MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c;
                        if (messageAgentActivity != null) {
                            messageAgentActivity.runOnUiThread(new MessageAgentActivity.RunnableC14426());
                            final MessageAgentActivity messageAgentActivity2 = (MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c;
                            if (messageAgentActivity2 != null) {
                                messageAgentActivity2.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.7
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        messageAgentActivity2.f3725e.m68602c(null);
                                    }
                                });
                                MessageAgentPresenterImpl.this.f3890g = true;
                                MessageAgentPresenterImpl.this.m68502d();
                                return;
                            }
                            throw null;
                        }
                        throw null;
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: d */
    public void m68502d() {
        Topic topic = this.f3887d;
        if (topic != null && !topic.isAttached() && Cache.getTinode().isConnected()) {
            this.f3887d.cleanSendingkey();
            Topic topic2 = this.f3887d;
            topic2.subscribe(null, topic2.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.11
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    MsgServerCtrl msgServerCtrl;
                    Topic topic3;
                    if (serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304 || (topic3 = MessageAgentPresenterImpl.this.f3887d) == null) {
                        return null;
                    }
                    topic3.reSubscribe().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.11.1
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage2) {
                            MsgServerCtrl msgServerCtrl2;
                            if (!(serverMessage2 == null || (msgServerCtrl2 = serverMessage2.ctrl) == null || msgServerCtrl2.code != 304)) {
                                MessageAgentPresenterImpl messageAgentPresenterImpl = MessageAgentPresenterImpl.this;
                                if (messageAgentPresenterImpl.f3887d == null) {
                                    return null;
                                }
                                ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).m68536e(2);
                            }
                            return null;
                        }
                    }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.11.2
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                            ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68536e(2);
                            return null;
                        }
                    });
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.12
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    ((MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c).m68536e(2);
                    return null;
                }
            });
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onData(MsgServerData msgServerData) {
        super.onData(msgServerData);
        if (msgServerData != null) {
            final StoredMessage storedMessage = new StoredMessage(msgServerData);
            final MessageAgentActivity messageAgentActivity = (MessageAgentActivity) this.f3886c;
            if (messageAgentActivity != null) {
                messageAgentActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.21
                    @Override // java.lang.Runnable
                    public void run() {
                        messageAgentActivity.f3725e.m68602c(storedMessage);
                    }
                });
                return;
            }
            throw null;
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onInfo(MsgServerInfo msgServerInfo) {
        super.onInfo(msgServerInfo);
        MessageAgentActivity messageAgentActivity = (MessageAgentActivity) this.f3886c;
        if (messageAgentActivity != null) {
            messageAgentActivity.runOnUiThread(new MessageAgentActivity.RunnableC143825());
            return;
        }
        throw null;
    }

    @Override // co.tinode.tinodesdk.ComTopic.ComListener, co.tinode.tinodesdk.Topic.JcTopicListener
    public void onMeta(MsgServerMeta<VxCard, PrivateType, VxCard, PrivateType> msgServerMeta) {
        Topic topic;
        super.onMeta(msgServerMeta);
        if (!(msgServerMeta == null || msgServerMeta.desc == null)) {
            ((MessageAgentActivity) this.f3886c).m68548a();
            MessageAgentActivity messageAgentActivity = (MessageAgentActivity) this.f3886c;
            if (messageAgentActivity != null) {
                messageAgentActivity.runOnUiThread(new MessageAgentActivity.RunnableC143825());
            } else {
                throw null;
            }
        }
        if (!JCCoreHttpInterface.isNull(msgServerMeta.fastId) && (topic = this.f3887d) != null) {
            topic.setFastId(msgServerMeta.fastId);
            MessageAgentActivity messageAgentActivity2 = (MessageAgentActivity) this.f3886c;
            if (messageAgentActivity2 != null) {
                messageAgentActivity2.runOnUiThread(new MessageAgentActivity.RunnableC14426());
                ((MessageAgentActivity) this.f3886c).m68536e(0);
            } else {
                throw null;
            }
        }
        this.f3891h = true;
        m68512a();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onOnline(boolean z) {
        ((MessageAgentActivity) this.f3886c).m68548a();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onPres(MsgServerPres msgServerPres) {
        super.onPres(msgServerPres);
        ((MessageAgentActivity) this.f3886c).m68548a();
    }
}
