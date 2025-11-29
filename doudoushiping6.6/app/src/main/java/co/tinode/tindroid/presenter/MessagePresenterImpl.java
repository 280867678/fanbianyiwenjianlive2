package co.tinode.tindroid.presenter;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.Log;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.MessageActivity;
import co.tinode.tindroid.bean.OnLineBean;
import co.tinode.tindroid.presenter.MessagePresenterImpl;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.NotConnectedException;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.advancedluban.Luban;
import co.tinode.tinodesdk.basic.advancedluban.OnCompressListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCMallData;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.MsgGetMeta;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
import com.fasterxml.jackson.core.C4767a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.rtmp.TXLivePushConfig;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONException;
import p477jc.mall.p486d.AbstractC18982a;
import p477jc.mall.p486d.C18983b;
import p477jc.mall.p487e.AbstractC18987d;
import p477jc.mall.p488f.AbstractC18998e;

/* loaded from: classes2.dex */
public class MessagePresenterImpl extends ComTopic.ComListener<VxCard> implements AbstractC18987d {

    /* renamed from: b */
    public Activity f3900b;

    /* renamed from: c */
    public AbstractC18998e f3901c;

    /* renamed from: d */
    public String f3902d;

    /* renamed from: e */
    public String f3903e;

    /* renamed from: f */
    public int f3904f;

    /* renamed from: g */
    public ComTopic<VxCard> f3905g;

    /* renamed from: h */
    public AbstractC18982a f3906h;

    /* renamed from: i */
    public JCMyOrderData f3907i;

    /* renamed from: j */
    public CountDownTimer f3908j;

    /* renamed from: m */
    public JSONArray f3911m;

    /* renamed from: n */
    public Map<String, Object> f3912n;

    /* renamed from: z */
    public List<AsyncTask> f3924z;

    /* renamed from: a */
    public final String f3899a = MessagePresenterImpl.class.getName();

    /* renamed from: k */
    public boolean f3909k = false;

    /* renamed from: l */
    public boolean f3910l = false;

    /* renamed from: o */
    public boolean f3913o = true;

    /* renamed from: p */
    public boolean f3914p = false;

    /* renamed from: q */
    public boolean f3915q = false;

    /* renamed from: r */
    public boolean f3916r = false;

    /* renamed from: s */
    public Timer f3917s = null;

    /* renamed from: t */
    public long f3918t = -1;

    /* renamed from: u */
    public long f3919u = -1;

    /* renamed from: v */
    public long f3920v = -1;

    /* renamed from: w */
    public boolean f3921w = false;

    /* renamed from: x */
    public boolean f3922x = false;

    /* renamed from: y */
    public boolean f3923y = false;

    /* renamed from: A */
    public Tinode.EventListener f3898A = new Tinode.EventListener() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.36
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onConnect(int i, String str, Map<String, Object> map) {
            super.onConnect(i, str, map);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDisconnect(boolean z, int i, String str) {
            super.onDisconnect(z, i, str);
            MessagePresenterImpl.this.f3905g.setmAttached(false);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onLogin(int i, String str) {
            super.onLogin(i, str);
            MessagePresenterImpl.this.m68482g();
        }
    };

    /* renamed from: co.tinode.tindroid.presenter.MessagePresenterImpl$35 */
    /* loaded from: classes2.dex */
    public class C177835 extends RequestCallback {
        public final /* synthetic */ int val$userComment;

        public C177835(int i) {
            this.val$userComment = i;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, String str, ResponseBean responseBean) {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            JCMyOrderData jCMyOrderData = MessagePresenterImpl.this.f3907i;
            if (jCMyOrderData != null) {
                jCMyOrderData.setUserComment(this.val$userComment);
                ((MessageActivity) MessagePresenterImpl.this.f3901c).m68556b();
            }
        }
    }

    /* renamed from: co.tinode.tindroid.presenter.MessagePresenterImpl$4 */
    /* loaded from: classes2.dex */
    public class C17804 extends RequestCallback {
        public C17804() {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, String str, ResponseBean responseBean) {
            JCCoreApplication.showJcToast(str);
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            JCMyOrderData jCMyOrderData = MessagePresenterImpl.this.f3907i;
            if (jCMyOrderData == null) {
                jCMyOrderData.setImStatus(1);
            }
            MessagePresenterImpl.this.m68493a(JCUIInterface.getInstance().parseDrafty4JCMessageForLinkAgent(MessagePresenterImpl.this.f3907i.getId(), 1, MessagePresenterImpl.this.f3907i.getAgentNickname()));
            MessagePresenterImpl.this.m68484e();
        }
    }

    public MessagePresenterImpl(Activity activity, AbstractC18998e eVar, String str, String str2, int i) {
        this.f3905g = null;
        this.f3900b = activity;
        this.f3901c = eVar;
        this.f3902d = str;
        this.f3903e = str2;
        this.f3904f = i;
        ComTopic<VxCard> comTopic = (ComTopic) Cache.getTinode().getTopicOrder(this.f3902d, this.f3903e);
        this.f3905g = comTopic;
        comTopic.setListener(this);
        if (this.f3905g.isAttached()) {
            this.f3905g.leave();
        }
        this.f3906h = new C18983b();
    }

    /* renamed from: a */
    public void m68501a() {
        if (this.f3907i != null) {
            if (JCCoreInterface.getMoneyView() == 2) {
                m68498a(1, this.f3907i.getId(), this.f3907i.getSkuId(), this.f3907i.getAmount(), this.f3907i.getBuyNum());
            } else if (this.f3907i == null) {
                JCCoreApplication.showJcToast("网络错误");
            } else {
                ((MessageActivity) this.f3901c).showWaitDialog();
                JCCoreHttpInterface.getInstance().skuGet(this.f3907i.getSkuId(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.11
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i, String str, ResponseBean responseBean) {
                        ((MessageActivity) MessagePresenterImpl.this.f3901c).hideWwatDialog();
                        if (100303 == i) {
                            JCCoreApplication.showJcToast("该商品已下架");
                        } else {
                            JCCoreApplication.showJcToast(str);
                        }
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        ((MessageActivity) MessagePresenterImpl.this.f3901c).hideWwatDialog();
                        if (MessagePresenterImpl.this.f3907i != null) {
                            final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.11.1
                            }.getType());
                            String str = "";
                            if (jCMallData.getOnlyOne() == 1) {
                                if (jCMallData.getMoney() < 1) {
                                    jCMallData.setMoney(MessagePresenterImpl.this.f3907i.getAmount());
                                }
                                final MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f3901c;
                                if (messageActivity != null) {
                                    if (!JCCoreHttpInterface.isNull(jCMallData.getName())) {
                                        str = jCMallData.getName();
                                    }
                                    DialogUtil.showBuyDialog(messageActivity, "确定购买?", str, JCCoreInterface.integer2Money(jCMallData.getMoney()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.14
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
                                            if (messagePresenterImpl.f3907i != null) {
                                                messagePresenterImpl.m68498a(1, messagePresenterImpl.f3907i.getId(), jCMallData.getId(), jCMallData.getMoney(), 1L);
                                            }
                                        }
                                    });
                                    return;
                                }
                                throw null;
                            } else if (jCMallData.getFixed() == 1) {
                                final MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                                JCMyOrderData jCMyOrderData = ((MessagePresenterImpl) messageActivity2.f3704d).f3907i;
                                if (jCMyOrderData != null) {
                                    if (!JCCoreHttpInterface.isNull(jCMyOrderData.getSkuName())) {
                                        str = ((MessagePresenterImpl) messageActivity2.f3704d).f3907i.getSkuName();
                                    }
                                    DialogUtil.showBuyDialog(messageActivity2, "确定购买?", str, JCCoreInterface.integer2Money(((MessagePresenterImpl) messageActivity2.f3704d).f3907i.getAmount()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.16
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
                                            if (messagePresenterImpl.f3907i != null) {
                                                messagePresenterImpl.m68498a(1, messagePresenterImpl.f3907i.getId(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getSkuId(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getAmount(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getBuyNum());
                                            }
                                        }
                                    });
                                }
                            } else {
                                final MessageActivity messageActivity3 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                                JCMyOrderData jCMyOrderData2 = ((MessagePresenterImpl) messageActivity3.f3704d).f3907i;
                                if (jCMyOrderData2 != null) {
                                    if (!JCCoreHttpInterface.isNull(jCMyOrderData2.getSkuName())) {
                                        str = ((MessagePresenterImpl) messageActivity3.f3704d).f3907i.getSkuName();
                                    }
                                    DialogUtil.showBuyDialog(messageActivity3, "确定购买?", str, JCCoreInterface.integer2Money(((MessagePresenterImpl) messageActivity3.f3704d).f3907i.getAmount()), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.15
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public void onClick(DialogInterface dialogInterface, int i) {
                                            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f3704d;
                                            if (messagePresenterImpl.f3907i != null) {
                                                messagePresenterImpl.m68498a(1, messagePresenterImpl.f3907i.getId(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getSkuId(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getAmount(), ((MessagePresenterImpl) MessageActivity.this.f3704d).f3907i.getBuyNum());
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public void m68500a(int i) {
        if (this.f3907i != null) {
            JCCoreHttpInterface.getInstance().orderUpdateStatus(this.f3907i.getId(), i, this.f3907i.getAgentTinodeIdEncode(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.30
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i2, String str, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    MessagePresenterImpl.this.m68484e();
                }
            });
        }
    }

    /* renamed from: a */
    public void m68499a(final int i, String str, final int i2, int i3, final StoredMessage storedMessage) {
        File file = new File(str);
        if (this.f3900b == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f3900b, file).putGear(i3).setMaxSize(140).setMaxWidth(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE).setMaxHeight(800).launch(new OnCompressListener() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.23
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
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.23.1
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ComTopic<VxCard> comTopic;
                                    String str2;
                                    String str3;
                                    final MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                                    Uri fromFile = Uri.fromFile(file2);
                                    StoredMessage storedMessage2 = storedMessage;
                                    if (messagePresenterImpl != null) {
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (messagePresenterImpl.f3900b == null || store == null || !store.isReady() || (comTopic = messagePresenterImpl.f3905g) == null || !comTopic.isAttached()) {
                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        } else {
                                            try {
                                                Bundle fileDetails = JCCoreInterface.getFileDetails(messagePresenterImpl.f3900b, fromFile);
                                                String string = fileDetails.getString("name");
                                                long j = fileDetails.getLong("size");
                                                String string2 = fileDetails.getString("mime");
                                                if (j == 0) {
                                                    String str4 = messagePresenterImpl.f3899a;
                                                    Log.d(str4, "File size is zero " + fromFile);
                                                } else {
                                                    InputStream openInputStream = messagePresenterImpl.f3900b.getContentResolver().openInputStream(fromFile);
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
                                                    Drafty parseOrder = Drafty.parseOrder(messagePresenterImpl.f3903e, 1, ConstantUtils.PLACEHOLDER_STR_ONE);
                                                    parseOrder.setOrderId(messagePresenterImpl.f3903e);
                                                    parseOrder.insertImage(0, string2, byteArray, i6, i7, string);
                                                    parseOrder.setOrderId(messagePresenterImpl.f3903e);
                                                    if (storedMessage2 != null) {
                                                        parseOrder.attachEnt(SpanFormatter.parseReply(storedMessage2));
                                                    }
                                                    final long msgDraft = store.msgDraft(messagePresenterImpl.f3905g, parseOrder);
                                                    store.msgReady(messagePresenterImpl.f3905g, msgDraft, null);
                                                    ((MessageActivity) messagePresenterImpl.f3901c).m68561a(msgDraft);
                                                    try {
                                                        try {
                                                            messagePresenterImpl.f3905g.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.29
                                                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                                    ((MessageActivity) MessagePresenterImpl.this.f3901c).m68554b(msgDraft);
                                                                    return null;
                                                                }
                                                            });
                                                        } catch (NotConnectedException e) {
                                                            e = e;
                                                            str2 = messagePresenterImpl.f3899a;
                                                            str3 = "sendMessage -- NotConnectedException";
                                                            Log.d(str2, str3, e);
                                                            openInputStream.close();
                                                            ((MessageActivity) messagePresenterImpl.f3901c).m68554b(msgDraft);
                                                            return null;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        str2 = messagePresenterImpl.f3899a;
                                                        str3 = "sendMessage -- Exception";
                                                        Log.d(str2, str3, e);
                                                        openInputStream.close();
                                                        ((MessageActivity) messagePresenterImpl.f3901c).m68554b(msgDraft);
                                                        return null;
                                                    }
                                                    openInputStream.close();
                                                    ((MessageActivity) messagePresenterImpl.f3901c).m68554b(msgDraft);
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
                        MessagePresenterImpl.this.m68499a(i, file2.getPath(), i2 + 1, 1, storedMessage);
                    } else {
                        MessagePresenterImpl.this.m68499a(i, file2.getPath(), i2 + 1, 4, storedMessage);
                    }
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:18|19|20|21|(3:132|22|23)|(5:134|25|(4:27|123|28|29)(3:33|(1:35)(1:36)|37)|(2:128|39)(1:42)|(1:44)(6:45|119|(1:(10:121|63|64|65|126|66|130|67|83|(9:(1:86)|87|(1:89)|90|(1:95)(1:94)|96|(1:(4:104|(2:105|(1:107)(1:135))|108|(1:110)))|111|112))(1:74))(2:76|77)|75|83|(0)))(1:(2:49|(2:51|(2:53|(1:55)(1:56))(1:57))(1:58))(1:59))|60|119|(0)(0)|75|83|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0126, code lost:
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013b  */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68497a(final long r18, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.presenter.MessagePresenterImpl.m68497a(long, java.lang.String):void");
    }

    /* renamed from: a */
    public void m68496a(final long j, String str, final int i, int i2) {
        File file = new File(str);
        if (this.f3900b == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f3900b, new File(str)).putGear(i2).setMaxSize(140).setMaxWidth(1000).setMaxHeight(800).launch(new OnCompressListener() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.26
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
                                if (MessagePresenterImpl.this.f3905g != null && MessagePresenterImpl.this.f3905g.isAttached()) {
                                    FileInputStream fileInputStream = new FileInputStream(file2);
                                    byte[] bArr = new byte[(int) file2.length()];
                                    fileInputStream.read(bArr);
                                    SqlStore store = BaseDb.getInstance().getStore();
                                    if (store != null && store.isReady()) {
                                        store.msgDraftUpdate(MessagePresenterImpl.this.f3905g, j, JCUIInterface.getInstance().parseDrafty4JCMessageForUploadPlugin(MessagePresenterImpl.this.f3903e, 5, C4767a.m54792a().encode(bArr), null));
                                        if (MessagePresenterImpl.this.f3904f == 1) {
                                            store.msgReady(MessagePresenterImpl.this.f3905g, j, null);
                                            MessagePresenterImpl.this.f3905g.syncOne(j, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.26.1
                                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                    C176626 r4 = C176626.this;
                                                    ((MessageActivity) MessagePresenterImpl.this.f3901c).m68554b(j);
                                                    return null;
                                                }
                                            });
                                        }
                                        ((MessageActivity) MessagePresenterImpl.this.f3901c).m68554b(j);
                                    }
                                    fileInputStream.close();
                                    return;
                                }
                                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            } catch (IOException e) {
                                e.printStackTrace();
                                ((MessageActivity) MessagePresenterImpl.this.f3901c).m68554b(j);
                            }
                        } else {
                            JCCoreApplication.showJcToast("文件超出最大限制");
                        }
                    } else if (i3 == 1) {
                        MessagePresenterImpl.this.m68496a(j, file2.getPath(), i + 1, 1);
                    } else {
                        MessagePresenterImpl.this.m68496a(j, file2.getPath(), i + 1, 4);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m68495a(AsyncTask asyncTask) {
        if (this.f3924z == null) {
            this.f3924z = new ArrayList();
        }
        this.f3924z.add(asyncTask);
    }

    /* renamed from: a */
    public void m68492a(String str) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (store != null && store.isReady()) {
            final long msgDraft = store.msgDraft(this.f3905g, Drafty.parseOrder(this.f3903e, 1, str));
            store.msgReady(this.f3905g, msgDraft, null);
            ((MessageActivity) this.f3901c).m68561a(msgDraft);
            this.f3905g.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.6
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    ((MessageActivity) MessagePresenterImpl.this.f3901c).m68554b(msgDraft);
                    return null;
                }
            });
        }
    }

    /* renamed from: a */
    public boolean m68493a(Drafty drafty) {
        ComTopic<VxCard> comTopic;
        if (this.f3907i == null || (comTopic = this.f3905g) == null || !comTopic.isAttached()) {
            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            return false;
        }
        drafty.setOrderId(this.f3903e);
        try {
            this.f3905g.publish(drafty, true).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.20
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    final MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f3901c;
                    if (messageActivity != null) {
                        messageActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.29
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC18987d dVar;
                                ComTopic<VxCard> comTopic2;
                                AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
                                MessageActivity messageActivity2 = (MessageActivity) agentMessageFragment.getActivity();
                                if (messageActivity2 != null && !messageActivity2.isDestroyed() && (dVar = messageActivity2.f3704d) != null && (comTopic2 = ((MessagePresenterImpl) dVar).f3905g) != null) {
                                    Queue<Long> sendQueueSuccess = comTopic2.getSendQueueSuccess();
                                    while (true) {
                                        Long poll = sendQueueSuccess.poll();
                                        if (poll != null) {
                                            StoredMessage loadMessageById = MessageDb.loadMessageById(((MessagePresenterImpl) messageActivity2.f3704d).f3905g, poll.longValue());
                                            agentMessageFragment.m68597b(loadMessageById);
                                            agentMessageFragment.m68598a(loadMessageById);
                                        } else {
                                            agentMessageFragment.m68601a();
                                            return;
                                        }
                                    }
                                }
                            }
                        });
                        return null;
                    }
                    throw null;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: b */
    public void m68489b() {
        if (this.f3905g != null && Cache.getTinode().isConnected() && Cache.getTinode().isAuthenticated()) {
            try {
                if (this.f3905g.isAttached()) {
                    this.f3905g.leave();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public void m68487c() {
        ComTopic<VxCard> comTopic;
        if (this.f3916r && (comTopic = this.f3905g) != null) {
            comTopic.noteRead();
        }
    }

    /* renamed from: d */
    public void m68485d() {
        ComTopic<VxCard> comTopic = this.f3905g;
        if (comTopic != null) {
            if (!StoredTopic.isAllDataLoaded(comTopic)) {
                try {
                    MsgGetMeta build = this.f3905g.getMetaGetBuilder().withGetEarlierData(20).build();
                    build.orderId = this.f3903e;
                    this.f3905g.getMeta(build).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.1
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                            ((MessageActivity) MessagePresenterImpl.this.f3901c).m68557a(false);
                            return null;
                        }
                    }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.2
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public PromisedReply<ServerMessage> onFailure(Exception exc) {
                            ((MessageActivity) MessagePresenterImpl.this.f3901c).m68557a(false);
                            return null;
                        }
                    });
                    return;
                } catch (Exception unused) {
                }
            }
            ((MessageActivity) this.f3901c).m68557a(false);
        }
    }

    /* renamed from: e */
    public void m68484e() {
        if (this.f3909k) {
            this.f3909k = false;
            return;
        }
        this.f3909k = true;
        if (this.f3913o) {
            ((MessageActivity) this.f3901c).m68549e(1);
        }
        JCCoreHttpInterface.getInstance().orderGet(this.f3903e, new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                MessagePresenterImpl.this.f3909k = false;
                MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                if (messagePresenterImpl.f3913o) {
                    ((MessageActivity) messagePresenterImpl.f3901c).m68549e(2);
                } else {
                    JCCoreApplication.showJcToast(str);
                }
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ((MessageActivity) MessagePresenterImpl.this.f3901c).m68549e(0);
                MessagePresenterImpl.this.f3907i = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.3.1
                }.getType());
                MessagePresenterImpl.this.f3909k = false;
                ((MessageActivity) MessagePresenterImpl.this.f3901c).m68556b();
                MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                JCMyOrderData jCMyOrderData = messagePresenterImpl.f3907i;
                if (jCMyOrderData != null) {
                    if ((jCMyOrderData.getOrderType() == 1 && (messagePresenterImpl.f3907i.getStatus() == 1 || messagePresenterImpl.f3907i.getStatus() == 8)) || (messagePresenterImpl.f3907i.getOrderType() == 2 && messagePresenterImpl.f3907i.getImStatus() == 1 && (messagePresenterImpl.f3907i.getStatus() == 1 || messagePresenterImpl.f3907i.getStatus() == 6 || messagePresenterImpl.f3907i.getStatus() == 7))) {
                        messagePresenterImpl.f3910l = true;
                    } else {
                        messagePresenterImpl.f3910l = false;
                    }
                    MessageActivity messageActivity = (MessageActivity) messagePresenterImpl.f3901c;
                    if (messageActivity != null) {
                        messageActivity.runOnUiThread(new MessageActivity.RunnableC138512());
                    } else {
                        throw null;
                    }
                }
                final MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                if (messagePresenterImpl2.f3907i != null) {
                    CountDownTimer countDownTimer = messagePresenterImpl2.f3908j;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    int i = messagePresenterImpl2.f3904f;
                    if (i != 1) {
                        ((MessageActivity) messagePresenterImpl2.f3901c).m68562a(i, messagePresenterImpl2.f3907i.getStatus(), 0L, 0L);
                    } else if (messagePresenterImpl2.f3907i.getStatus() == 1 || messagePresenterImpl2.f3907i.getStatus() == 8) {
                        long checkRemainingTine = JCUIInterface.checkRemainingTine(messagePresenterImpl2.f3907i.getCreateTime(), messagePresenterImpl2.f3907i.getCurrentTime(), messagePresenterImpl2.f3907i.getOrderTimeOut());
                        final long orderTimeOut = messagePresenterImpl2.f3907i.getOrderTimeOut() * 60 * 1000;
                        CountDownTimer countDownTimer2 = new CountDownTimer(checkRemainingTine, 1000L) { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.16
                            @Override // android.os.CountDownTimer
                            public void onFinish() {
                                MessagePresenterImpl.this.m68483f();
                                MessagePresenterImpl messagePresenterImpl3 = MessagePresenterImpl.this;
                                ((MessageActivity) messagePresenterImpl3.f3901c).m68562a(messagePresenterImpl3.f3904f, messagePresenterImpl3.f3907i.getStatus(), 0L, 0L);
                                MessagePresenterImpl messagePresenterImpl4 = MessagePresenterImpl.this;
                                if (messagePresenterImpl4.f3908j != null) {
                                    messagePresenterImpl4.f3908j = null;
                                }
                            }

                            @Override // android.os.CountDownTimer
                            public void onTick(long j) {
                                MessagePresenterImpl messagePresenterImpl3 = MessagePresenterImpl.this;
                                ((MessageActivity) messagePresenterImpl3.f3901c).m68562a(messagePresenterImpl3.f3904f, messagePresenterImpl3.f3907i.getStatus(), j, orderTimeOut);
                            }
                        };
                        messagePresenterImpl2.f3908j = countDownTimer2;
                        countDownTimer2.start();
                    } else {
                        ((MessageActivity) messagePresenterImpl2.f3901c).m68562a(messagePresenterImpl2.f3904f, messagePresenterImpl2.f3907i.getStatus(), 0L, 0L);
                    }
                }
                final MessagePresenterImpl messagePresenterImpl3 = MessagePresenterImpl.this;
                if (messagePresenterImpl3.f3907i != null) {
                    AbstractC18982a aVar = messagePresenterImpl3.f3906h;
                    String str = "" + messagePresenterImpl3.f3907i.getAgentId();
                    RequestCallback requestCallback = new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.17
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i2, String str2, ResponseBean responseBean2) {
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean2) {
                            Cache.getTinode().updateTopicOnline(MessagePresenterImpl.this.f3902d, ((OnLineBean) new Gson().fromJson(responseBean2.getData(), new TypeToken<OnLineBean>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.17.1
                            }.getType())).getOnlineStatus() == 1 ? "on" : "off");
                            ((MessageActivity) MessagePresenterImpl.this.f3901c).m68552c();
                        }
                    };
                    C18983b bVar = (C18983b) aVar;
                    if (bVar != null) {
                        HashMap hashMap = new HashMap();
                        bVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.GET, "/application/api/agent/get/online/" + str, hashMap)).mo8430a(requestCallback);
                    } else {
                        throw null;
                    }
                }
                final MessagePresenterImpl messagePresenterImpl4 = MessagePresenterImpl.this;
                if (messagePresenterImpl4.f3907i != null && (messagePresenterImpl4.f3911m == null || messagePresenterImpl4.f3922x)) {
                    messagePresenterImpl4.f3922x = false;
                    JCCoreHttpInterface.getInstance().payBenefit(messagePresenterImpl4.f3907i.getId(), new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.18
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i2, String str2, ResponseBean responseBean2) {
                            JCCoreApplication.showJcToast(str2);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean2) {
                            try {
                                MessagePresenterImpl.this.f3911m = responseBean2.getSource().getJSONArray("data");
                                MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                                if (messageActivity2 != null) {
                                    messageActivity2.runOnUiThread(new MessageActivity.RunnableC138512());
                                    return;
                                }
                                throw null;
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    });
                }
                final MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                if (messageActivity2 != null) {
                    messageActivity2.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.13
                        @Override // java.lang.Runnable
                        public void run() {
                            MessageActivity.this.f3705e.m68596c(null);
                        }
                    });
                    MessagePresenterImpl messagePresenterImpl5 = MessagePresenterImpl.this;
                    if (messagePresenterImpl5.f3914p) {
                        if ((messagePresenterImpl5.f3907i.getStatus() == 2 && MessagePresenterImpl.this.f3907i.getUserComment() == 0) || MessagePresenterImpl.this.f3907i.getStatus() == 2 || MessagePresenterImpl.this.f3907i.getStatus() == 3 || MessagePresenterImpl.this.f3907i.getStatus() == 4 || MessagePresenterImpl.this.f3907i.getStatus() == 5) {
                            ((MessageActivity) MessagePresenterImpl.this.f3901c).m68564a();
                        }
                        MessagePresenterImpl.this.f3914p = false;
                    } else if (messagePresenterImpl5.f3913o && messagePresenterImpl5.f3907i.getStatus() == 2 && MessagePresenterImpl.this.f3907i.getUserComment() == 0) {
                        ((MessageActivity) MessagePresenterImpl.this.f3901c).m68564a();
                    }
                    MessagePresenterImpl.this.m68482g();
                    MessagePresenterImpl.this.f3913o = false;
                    return;
                }
                throw null;
            }
        });
    }

    /* renamed from: f */
    public void m68483f() {
        if (this.f3907i != null) {
            JCCoreHttpInterface.getInstance().orderUpdateStatusTimeOut(this.f3907i.getId(), 5, new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.13
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    if (i == 100302) {
                        MessagePresenterImpl.this.f3914p = true;
                        MessagePresenterImpl.this.m68484e();
                        return;
                    }
                    new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.13.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MessagePresenterImpl.this.m68483f();
                        }
                    }, 6000L);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    MessagePresenterImpl.this.f3914p = true;
                    MessagePresenterImpl.this.m68484e();
                }
            });
        }
    }

    /* renamed from: g */
    public void m68482g() {
        ComTopic<VxCard> comTopic = this.f3905g;
        if (comTopic != null && !comTopic.isAttached() && Cache.getTinode().isConnected()) {
            this.f3905g.cleanSendingkey();
            ComTopic<VxCard> comTopic2 = this.f3905g;
            comTopic2.subscribe(null, comTopic2.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.21
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    MsgServerCtrl msgServerCtrl;
                    ComTopic<VxCard> comTopic3;
                    if (serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304 || (comTopic3 = MessagePresenterImpl.this.f3905g) == null) {
                        return null;
                    }
                    comTopic3.reSubscribe();
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.22
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    return null;
                }
            });
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onData(MsgServerData msgServerData) {
        super.onData(msgServerData);
        final StoredMessage storedMessage = new StoredMessage(msgServerData);
        int i = storedMessage.msgType;
        if (i == 1 || i == 7 || i == 14 || i == 10) {
            int i2 = storedMessage.msgType;
            if (!(i2 == 10 || i2 == 14)) {
                this.f3914p = true;
            }
            if (storedMessage.msgType == 1) {
                this.f3922x = true;
            }
            if (storedMessage.msgType == 7) {
                final MessageActivity messageActivity = (MessageActivity) this.f3901c;
                if (messageActivity != null) {
                    messageActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.34
                        @Override // java.lang.Runnable
                        public void run() {
                            AgentMessageFragment agentMessageFragment = MessageActivity.this.f3705e;
                            if (agentMessageFragment != null) {
                                agentMessageFragment.f3523b.getChatInputView().setReplyMessage(null);
                            }
                        }
                    });
                } else {
                    throw null;
                }
            }
            m68484e();
        }
        final MessageActivity messageActivity2 = (MessageActivity) this.f3901c;
        if (messageActivity2 != null) {
            messageActivity2.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.32
                @Override // java.lang.Runnable
                public void run() {
                    MessageActivity.this.f3705e.m68596c(storedMessage);
                }
            });
            if (this.f3904f != 1 && !storedMessage.isMine() && storedMessage.msgType == 0) {
                m68490a(true);
                return;
            }
            return;
        }
        throw null;
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onInfo(MsgServerInfo msgServerInfo) {
        super.onInfo(msgServerInfo);
        ("" + msgServerInfo.orderId).equals("" + this.f3903e);
    }

    @Override // co.tinode.tinodesdk.ComTopic.ComListener, co.tinode.tinodesdk.Topic.JcTopicListener
    public void onMeta(MsgServerMeta<VxCard, PrivateType, VxCard, PrivateType> msgServerMeta) {
        super.onMeta(msgServerMeta);
        if (!(msgServerMeta == null || msgServerMeta.desc == null)) {
            ((MessageActivity) this.f3901c).m68552c();
            final MessageActivity messageActivity = (MessageActivity) this.f3901c;
            if (messageActivity != null) {
                messageActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageActivity.37
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageActivity.this.f3705e.f3522a.notifyDataSetChanged();
                    }
                });
            } else {
                throw null;
            }
        }
        this.f3916r = true;
        m68487c();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onOnline(boolean z) {
        ((MessageActivity) this.f3901c).m68552c();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onPres(MsgServerPres msgServerPres) {
        super.onPres(msgServerPres);
        ((MessageActivity) this.f3901c).m68552c();
    }

    /* renamed from: a */
    public void m68498a(final int i, final String str, final String str2, final long j, final long j2) {
        if (this.f3907i == null) {
            ((MessageActivity) this.f3901c).hideWwatDialog();
            return;
        }
        ((MessageActivity) this.f3901c).showWaitDialog();
        JCCoreHttpInterface.getInstance().orderAgain(JCCoreInterface.getInstance().getJcCoreUserData().getOrderAgainMode(), i, str, str2, j, j2, new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.12
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str3, ResponseBean responseBean) {
                ((MessageActivity) MessagePresenterImpl.this.f3901c).hideWwatDialog();
                if (i2 == 100301) {
                    final MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f3901c;
                    if (messageActivity != null) {
                        DialogUtil.showDialog(messageActivity, null, str3, null, "确定", null, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.17
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                            }
                        });
                        return;
                    }
                    throw null;
                } else if (i2 == 777777) {
                    AbstractC18998e eVar = MessagePresenterImpl.this.f3901c;
                    final String str4 = str;
                    final String str5 = str2;
                    final long j3 = j;
                    final long j4 = j2;
                    final MessageActivity messageActivity2 = (MessageActivity) eVar;
                    if (messageActivity2 != null) {
                        DialogUtil.showMuchOrderDialog(messageActivity2, "该代理超出最大订单量，可能造成订单处理缓慢，是否继续进行？", new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.18
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68498a(2, str4, str5, j3, j4);
                            }
                        });
                        return;
                    }
                    throw null;
                } else if (i2 == 666666) {
                    final JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.12.2
                    }.getType());
                    if (jCMallData != null) {
                        DialogUtil.showPriceChangeDialog(MessagePresenterImpl.this.f3900b, jCMallData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.12.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                C174512 r9 = C174512.this;
                                MessagePresenterImpl.this.m68498a(i, str, str2, jCMallData.getAmount(), j2);
                            }
                        });
                    }
                } else if (100501 != i2) {
                    JCCoreApplication.showJcToast(str3);
                }
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ((MessageActivity) MessagePresenterImpl.this.f3901c).hideWwatDialog();
                final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.12.1
                }.getType());
                if (jCMyOrderData.getResultStatus() == 0) {
                    MessagePresenterImpl.this.m68489b();
                    ((MessageActivity) MessagePresenterImpl.this.f3901c).finish();
                    JCUIInterface.getInstance().startJCMsgActivity(MessagePresenterImpl.this.f3900b, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                    JCUIInterface.getInstance().loadOrders();
                    if (jCMyOrderData.getOrderType() == 1) {
                        JCUIInterface.getInstance().stopJCWait();
                    }
                    JCUIInterface.getInstance().setHasCreateOrder(true);
                } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                    JCUIInterface.getInstance().startJCWaitActivity(MessagePresenterImpl.this.f3900b, jCMyOrderData, true);
                    ((MessageActivity) MessagePresenterImpl.this.f3901c).finish();
                } else if (jCMyOrderData.getResultStatus() == 2) {
                    final MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f3901c;
                    if (messageActivity != null) {
                        DialogUtil.showHasOrderDialog(messageActivity, jCMyOrderData.getSkuName(), jCMyOrderData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.MessageActivity.20
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                ((MessagePresenterImpl) MessageActivity.this.f3704d).m68489b();
                                MessageActivity.this.finish();
                                JCUIInterface.getInstance().startJCMsgActivity(MessageActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                                JCUIInterface.getInstance().setHasCreateOrder(true);
                            }
                        });
                        return;
                    }
                    throw null;
                } else if (jCMyOrderData.getResultStatus() == 4) {
                    JCCoreApplication.showJcToast("下单失败，请勿在不同设备同时下单！");
                } else if (jCMyOrderData.getResultStatus() == 5) {
                    MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                    if (messageActivity2 != null) {
                        DialogUtil.showNoAgentDialog(messageActivity2);
                        return;
                    }
                    throw null;
                } else if (jCMyOrderData.getResultStatus() == 6) {
                    MessageActivity messageActivity3 = (MessageActivity) MessagePresenterImpl.this.f3901c;
                    if (messageActivity3 != null) {
                        DialogUtil.showLimitDialog(messageActivity3, "");
                        return;
                    }
                    throw null;
                } else {
                    JCCoreApplication.showJcToast("网络异常");
                }
            }
        });
    }

    /* renamed from: a */
    public void m68490a(boolean z) {
        JCMyOrderData jCMyOrderData;
        if (this.f3904f != 1 && !this.f3915q && (jCMyOrderData = this.f3907i) != null && jCMyOrderData.getImStatus() != 1) {
            if (!this.f3921w || !(this.f3907i.getStatus() == 1 || this.f3907i.getStatus() == 6 || this.f3907i.getStatus() == 7)) {
                if (z && this.f3907i != null) {
                    JCCoreHttpInterface.getInstance().orderUpdateStatusInputToolbar(this.f3907i.getId(), 1, new RequestCallback() { // from class: co.tinode.tindroid.presenter.MessagePresenterImpl.5
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(int i, String str, ResponseBean responseBean) {
                            JCCoreApplication.showJcToast(str);
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(ResponseBean responseBean) {
                            JCMyOrderData jCMyOrderData2 = MessagePresenterImpl.this.f3907i;
                            if (jCMyOrderData2 == null) {
                                jCMyOrderData2.setImStatus(1);
                            }
                            MessagePresenterImpl.this.m68484e();
                        }
                    });
                }
            } else if (this.f3907i != null) {
                JCCoreHttpInterface.getInstance().orderUpdateStatusInputToolbar(this.f3907i.getId(), 1, new C17804());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023d A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea A[Catch: IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x00f2, blocks: (B:22:0x0088, B:29:0x00a2, B:32:0x00ac, B:48:0x00cf, B:56:0x00ea), top: B:113:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0188 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0195 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a5 A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022c A[Catch: IOException -> 0x0161, TryCatch #3 {IOException -> 0x0161, blocks: (B:68:0x014f, B:72:0x0166, B:73:0x016c, B:75:0x0188, B:79:0x0191, B:81:0x0195, B:83:0x0199, B:87:0x01a5, B:88:0x01d8, B:90:0x01de, B:91:0x01e2, B:93:0x0206, B:94:0x020d, B:95:0x022c, B:96:0x0234, B:98:0x0238, B:100:0x023d, B:101:0x0241), top: B:112:0x014f }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m68491a(java.lang.String r28, co.tinode.tinodesdk.p041db.StoredMessage r29) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.presenter.MessagePresenterImpl.m68491a(java.lang.String, co.tinode.tinodesdk.db.StoredMessage):void");
    }
}
