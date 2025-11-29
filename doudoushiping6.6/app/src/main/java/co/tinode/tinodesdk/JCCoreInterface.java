package co.tinode.tinodesdk;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.p019v4.app.NotificationCompat;
import android.support.p019v4.internal.view.SupportMenu;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.webkit.MimeTypeMap;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.advancedluban.Luban;
import co.tinode.tinodesdk.basic.advancedluban.OnCompressListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.listener.JcOperateListener;
import co.tinode.tinodesdk.listener.JcSendListener;
import co.tinode.tinodesdk.listener.JcUploadListener;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCConfigData;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.JCInitData;
import co.tinode.tinodesdk.model.PromisedMessage;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredMessageContainer;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.utils.C10723w;
import com.tencent.rtmp.TXLivePushConfig;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;
import p477jc.glide.load.model.LazyHeaders;

/* loaded from: classes3.dex */
public class JCCoreInterface {
    public static final String CHANEL_NAME = "chanel_name";
    private static final String CHANNEL_ID = "channel_id";
    public static final String PW_PATTERN = "^(?=.*[0-9].*)(?=.*[A-Z].*)(?=.*[a-z].*).{8,32}|(^$)";
    private static final String TAG = "co.tinode.tinodesdk.JCCoreInterface";
    public static final String TIME_FORMAT_DATE = "yyyy-MM-dd";
    public static final String TIME_FORMAT_HHmm = "HH:mm";
    public static final String TIME_FORMAT_LONG = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT_MMdd = "MM-dd";
    public static final String TIME_FORMAT_MMddHHmm = "MM-dd HH:mm";
    public static final String TIME_FORMAT_yyyyMMddHHmm = "yyyy-MM-dd HH:mm";
    private static final String VERSION = "1.0.0";
    public static boolean debug = false;
    private static JCCoreInterface instance = null;
    private static LazyHeaders lazyHeaders = null;
    private static SimpleDateFormat sdfHHmm = null;
    private static SimpleDateFormat sdfLong = null;
    private static SimpleDateFormat sdfMMdd = null;
    private static SimpleDateFormat sdfyyyyMMdd = null;
    private static SimpleDateFormat sdfyyyyMMddHHmm = null;
    public static final String system = "2";
    static byte times;
    String channelId;
    String channelName;
    private JCConfigData jcConfigData;
    Timer metaTimer;
    Notification notification;
    NotificationManager notificationManager;

    /* loaded from: classes3.dex */
    public interface JCAppConfigCallback {
        void error(int i, String str);

        void success(HashMap<String, Object> hashMap);
    }

    /* loaded from: classes3.dex */
    public interface JCAppLoginCallback {
        void error(int i, String str);

        void success(HashMap<String, Object> hashMap);
    }

    /* loaded from: classes3.dex */
    public interface JCAppLogoutCallback {
        void error(int i, String str);

        void success(HashMap<String, Object> hashMap);
    }

    /* loaded from: classes3.dex */
    public interface JCIMLoginListener {
        void jcIMLoginError(int i, String str);

        void jcIMLoginSuccess(HashMap<String, Object> hashMap);
    }

    /* loaded from: classes3.dex */
    public enum LoginStatus {
        STATUS_NONE,
        STATUS_LOGINED,
        STATUS_LOGINING,
        STATUS_LOGOUT
    }

    public static String getVersion() {
        return "1.0.0";
    }

    public void jcLogin() {
    }

    public static JCCoreInterface getInstance() {
        if (instance == null) {
            instance = new JCCoreInterface();
        }
        return instance;
    }

    public static int getMoneyView() {
        return getInstance().getJcConfigData().getJcInitData().getMoneyView();
    }

    public static String getTopic() {
        return getInstance().getJcConfigData().getJcInitData().getTopic();
    }

    public static int getOrderViewMax() {
        return getInstance().getJcConfigData().getJcInitData().getOrderViewMax();
    }

    public static String getHttpHost() {
        return getInstance().getJcConfigData().getHttpHost();
    }

    public static String getWebSocket() {
        return getInstance().getJcConfigData().getWebsocketHost();
    }

    public JCInitData getJcAppConfigData() {
        return getInstance().getJcConfigData().getJcInitData();
    }

    public JCCoreUserData getJcAppLoginData() {
        return getInstance().getJcConfigData().getJcCoreUserData();
    }

    public String getToken() {
        return getInstance().getJcConfigData().getJcInitData().getToken();
    }

    public int getPlatformId() {
        return getInstance().getJcConfigData().getJcInitData().getPlatformId();
    }

    public JCCoreUserData getJcCoreUserData() {
        return getInstance().getJcConfigData().getJcCoreUserData();
    }

    public int getJcLoginStatus() {
        if (getJcConfigData().isLogin()) {
            if (Cache.getTinode().isAuthenticated()) {
                return LoginStatus.STATUS_LOGINED.ordinal();
            }
            if (Cache.getTinode().isReconnecting()) {
                return LoginStatus.STATUS_LOGINING.ordinal();
            }
        }
        return LoginStatus.STATUS_LOGOUT.ordinal();
    }

    public JCCoreUserData getJcLoginUser() {
        return getInstance().getJcConfigData().getJcCoreUserData();
    }

    public void jcAppConfig(String str, String str2, String str3) {
        getJcConfigData();
        this.jcConfigData.setHost("http://" + str + C16737c.f52579I + str2, str + C16737c.f52579I + str3);
        this.jcConfigData.setJcInitData(null);
        this.jcConfigData.setJcCoreUserData(null);
        this.jcConfigData.save();
        lazyHeaders = null;
    }

    public void jcAppConfig(String str, String str2) {
        getJcConfigData();
        this.jcConfigData.setHost(str, str2);
        this.jcConfigData.setJcInitData(null);
        this.jcConfigData.setJcCoreUserData(null);
        this.jcConfigData.save();
        Log.i("服务器地址配置", "" + str + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
    }

    public JCConfigData getJcConfigData() {
        if (this.jcConfigData == null) {
            this.jcConfigData = JCConfigData.getInstance();
        }
        return this.jcConfigData;
    }

    public void jcAppConfig(final String str, final String str2, final String str3, final JCAppConfigCallback jCAppConfigCallback) {
        if (getJcConfigData().isCfg()) {
            JCCoreHttpInterface.getInstance().init(str, str2, str3, new RequestCallback() { // from class: co.tinode.tinodesdk.JCCoreInterface.1
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    JCInitData jCInitData = (JCInitData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCInitData>() { // from class: co.tinode.tinodesdk.JCCoreInterface.1.1
                    }.getType());
                    jCInitData.setAppFlag(str);
                    jCInitData.setAppKey(str2);
                    jCInitData.setAppSecret(str3);
                    JCCoreInterface.this.getJcConfigData();
                    JCCoreInterface.this.jcConfigData.setJcInitData(jCInitData);
                    JCCoreInterface.this.jcConfigData.setJcCoreUserData(null);
                    JCCoreInterface.this.jcConfigData.save();
                    JCAppConfigCallback jCAppConfigCallback2 = jCAppConfigCallback;
                    if (jCAppConfigCallback2 != null) {
                        jCAppConfigCallback2.success(new HashMap<>());
                    }
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str4, ResponseBean responseBean) {
                    JCAppConfigCallback jCAppConfigCallback2 = jCAppConfigCallback;
                    if (jCAppConfigCallback2 != null) {
                        jCAppConfigCallback2.error(i, str4);
                    }
                }
            });
        } else if (jCAppConfigCallback != null) {
            jCAppConfigCallback.error(-1, "服务器地址未配置");
        }
    }

    public void jcAppUnConfig() {
        getJcConfigData();
        this.jcConfigData.setHost(null, null);
        this.jcConfigData.setJcInitData(null);
        this.jcConfigData.setJcCoreUserData(null);
        this.jcConfigData.save();
    }

    public void jcAppLogin(final String str, final String str2, final int i, final String str3, final String str4, final int i2, final JCAppLoginCallback jCAppLoginCallback) {
        if (getJcConfigData().isInit()) {
            JCCoreHttpInterface.getInstance().login(str, str2, i, str3, str4, i2, new RequestCallback() { // from class: co.tinode.tinodesdk.JCCoreInterface.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    if (jCAppLoginCallback == null) {
                        return;
                    }
                    if (JCCoreHttpInterface.isNull(responseBean.getData())) {
                        JCCoreInterface.this.jcAppAddUser(str, i, str4, str2, str3, i2, jCAppLoginCallback);
                        return;
                    }
                    JCCoreUserData jCCoreUserData = (JCCoreUserData) new Gson().fromJson(responseBean.getData(), (Class<Object>) JCCoreUserData.class);
                    jCCoreUserData.setPassword("75c4f273b92e4323bbfd4d6e7735d900");
                    jCCoreUserData.setUserName(str2);
                    jCCoreUserData.setUserClass(i);
                    jCCoreUserData.setUserHeaderPic(str4);
                    jCCoreUserData.setUserNickName(str3);
                    jCCoreUserData.setUserId(str);
                    jCCoreUserData.setModule(i2);
                    JCCoreInterface.this.getJcConfigData();
                    JCCoreInterface.this.jcConfigData.setJcCoreUserData(jCCoreUserData);
                    JCCoreInterface.this.jcConfigData.save();
                    JCCoreInterface.this.jcIMLogin(new JCIMLoginListener() { // from class: co.tinode.tinodesdk.JCCoreInterface.2.1
                        @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                        public void jcIMLoginSuccess(HashMap<String, Object> hashMap) {
                            jCAppLoginCallback.success(new HashMap<>());
                        }

                        @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                        public void jcIMLoginError(int i3, String str5) {
                            if (jCAppLoginCallback != null) {
                                jCAppLoginCallback.error(i3, str5);
                            }
                        }
                    });
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i3, String str5, ResponseBean responseBean) {
                    JCAppLoginCallback jCAppLoginCallback2 = jCAppLoginCallback;
                    if (jCAppLoginCallback2 != null) {
                        jCAppLoginCallback2.error(i3, str5);
                    }
                }
            });
        } else if (jCAppLoginCallback != null) {
            jCAppLoginCallback.error(-1, "应用未初始化。");
        }
    }

    public void jcAppAddUser(final String str, final int i, final String str2, final String str3, final String str4, final int i2, final JCAppLoginCallback jCAppLoginCallback) {
        JCCoreHttpInterface.getInstance().addUser(str, i, str2, str3, str4, new RequestCallback() { // from class: co.tinode.tinodesdk.JCCoreInterface.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCCoreInterface.this.jcAppLogin(str, str3, i, str4, str2, i2, jCAppLoginCallback);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i3, String str5, ResponseBean responseBean) {
                JCAppLoginCallback jCAppLoginCallback2 = jCAppLoginCallback;
                if (jCAppLoginCallback2 != null) {
                    jCAppLoginCallback2.error(i3, str5);
                }
            }
        });
    }

    public void jcReIMLogin(final JCIMLoginListener jCIMLoginListener) {
        boolean z;
        JCCoreApplication.getAppContext();
        final String str = "" + getInstance().getJcCoreUserData().getId();
        final String password = getInstance().getJcCoreUserData().getPassword();
        if (!JCCoreHttpInterface.isNull(str) && !JCCoreHttpInterface.isNull(password)) {
            String hostName = Cache.getHostName();
            try {
                if (hostName.startsWith("ws://")) {
                    hostName = hostName.substring(5, hostName.length());
                } else if (hostName.startsWith("wss://")) {
                    z = true;
                    hostName = hostName.substring(6, hostName.length());
                    Cache.getTinode().logout();
                    final Tinode tinode = Cache.getTinode();
                    tinode.connect(hostName, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.6
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                            return tinode.loginBasic(str, password);
                        }
                    }, null).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.4
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                            if (serverMessage.ctrl.code < 300 || !serverMessage.ctrl.text.contains("validate credentials")) {
                                JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                                if (jCIMLoginListener2 != null) {
                                    jCIMLoginListener2.jcIMLoginSuccess(new HashMap<>());
                                }
                            } else {
                                JCIMLoginListener jCIMLoginListener3 = jCIMLoginListener;
                                if (jCIMLoginListener3 != null) {
                                    jCIMLoginListener3.jcIMLoginError(0, "登录失败");
                                }
                            }
                            Cache.getTinode().attachMeTopic(null);
                            return null;
                        }
                    }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.5
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public PromisedReply<ServerMessage> onFailure(Exception exc) {
                            Log.d("TAG", "Login failed", exc);
                            JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                            if (jCIMLoginListener2 == null) {
                                return null;
                            }
                            jCIMLoginListener2.jcIMLoginError(0, "登录失败" + exc);
                            return null;
                        }
                    });
                    return;
                }
                tinode.connect(hostName, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.6
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                        return tinode.loginBasic(str, password);
                    }
                }, null).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.4
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        if (serverMessage.ctrl.code < 300 || !serverMessage.ctrl.text.contains("validate credentials")) {
                            JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                            if (jCIMLoginListener2 != null) {
                                jCIMLoginListener2.jcIMLoginSuccess(new HashMap<>());
                            }
                        } else {
                            JCIMLoginListener jCIMLoginListener3 = jCIMLoginListener;
                            if (jCIMLoginListener3 != null) {
                                jCIMLoginListener3.jcIMLoginError(0, "登录失败");
                            }
                        }
                        Cache.getTinode().attachMeTopic(null);
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.5
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) {
                        Log.d("TAG", "Login failed", exc);
                        JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                        if (jCIMLoginListener2 == null) {
                            return null;
                        }
                        jCIMLoginListener2.jcIMLoginError(0, "登录失败" + exc);
                        return null;
                    }
                });
                return;
            } catch (Exception e) {
                Log.e("TAG", "Something went wrong", e);
                if (jCIMLoginListener != null) {
                    jCIMLoginListener.jcIMLoginError(0, "登录失败" + e);
                    return;
                }
                return;
            }
            z = false;
            Cache.getTinode().logout();
            final Tinode tinode2 = Cache.getTinode();
        }
    }

    public void jcIMLogin(final JCIMLoginListener jCIMLoginListener) {
        boolean z;
        jcLogout(null);
        final String str = "" + getInstance().getJcCoreUserData().getId();
        final String password = getInstance().getJcCoreUserData().getPassword();
        String hostName = Cache.getHostName();
        try {
            if (hostName.startsWith("ws://")) {
                hostName = hostName.substring(5, hostName.length());
            } else if (hostName.startsWith("wss://")) {
                z = true;
                hostName = hostName.substring(6, hostName.length());
                final Tinode tinode = Cache.getTinode();
                tinode.connect(hostName, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.9
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                        return tinode.loginBasic(str, password);
                    }
                }, null).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.7
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        if (serverMessage.ctrl.code < 300 || !serverMessage.ctrl.text.contains("validate credentials")) {
                            JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                            if (jCIMLoginListener2 != null) {
                                jCIMLoginListener2.jcIMLoginSuccess(new HashMap<>());
                            }
                        } else {
                            JCIMLoginListener jCIMLoginListener3 = jCIMLoginListener;
                            if (jCIMLoginListener3 != null) {
                                jCIMLoginListener3.jcIMLoginError(0, "登录失败");
                            }
                        }
                        Cache.getTinode().attachMeTopic(null);
                        return null;
                    }
                }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.8
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<ServerMessage> onFailure(Exception exc) {
                        Log.d("TAG", "Login failed", exc);
                        JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                        if (jCIMLoginListener2 == null) {
                            return null;
                        }
                        jCIMLoginListener2.jcIMLoginError(0, "登录失败" + exc);
                        return null;
                    }
                });
                return;
            }
            tinode.connect(hostName, z).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.9
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    return tinode.loginBasic(str, password);
                }
            }, null).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.7
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    if (serverMessage.ctrl.code < 300 || !serverMessage.ctrl.text.contains("validate credentials")) {
                        JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                        if (jCIMLoginListener2 != null) {
                            jCIMLoginListener2.jcIMLoginSuccess(new HashMap<>());
                        }
                    } else {
                        JCIMLoginListener jCIMLoginListener3 = jCIMLoginListener;
                        if (jCIMLoginListener3 != null) {
                            jCIMLoginListener3.jcIMLoginError(0, "登录失败");
                        }
                    }
                    Cache.getTinode().attachMeTopic(null);
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.8
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply<ServerMessage> onFailure(Exception exc) {
                    Log.d("TAG", "Login failed", exc);
                    JCIMLoginListener jCIMLoginListener2 = jCIMLoginListener;
                    if (jCIMLoginListener2 == null) {
                        return null;
                    }
                    jCIMLoginListener2.jcIMLoginError(0, "登录失败" + exc);
                    return null;
                }
            });
            return;
        } catch (Exception e) {
            Log.e("TAG", "Something went wrong", e);
            if (jCIMLoginListener != null) {
                jCIMLoginListener.jcIMLoginError(0, "登录失败" + e);
                return;
            }
            return;
        }
        z = false;
        final Tinode tinode2 = Cache.getTinode();
    }

    public boolean isJCUILogin() {
        Tinode tinode = Cache.getTinode();
        return tinode.isConnected() && tinode.isAuthenticated() && !tinode.isReconnecting();
    }

    public boolean isJCUIHttpLogin() {
        return getJcConfigData().isLogin();
    }

    public void jcLogout(JCAppLogoutCallback jCAppLogoutCallback) {
        Cache.invalidate();
        BaseDb.getInstance().reload();
        AppManager.getInst().releaseAllAcitivities();
        if (jCAppLogoutCallback != null) {
            jCAppLogoutCallback.success(new HashMap<>());
        }
    }

    public void jcHttpLogout(JCAppLogoutCallback jCAppLogoutCallback) {
        this.jcConfigData = null;
    }

    public int getUnreadOrder(String str, String str2) {
        if (BaseDb.getInstance().getmAcc() == null) {
            return 0;
        }
        return Cache.getTinode().getTopicOrder(str, str2).getUnreadCount();
    }

    public int getUnreadAllOrder() {
        List<Topic> loadTopicsOrder = Cache.getTinode().loadTopicsOrder();
        int i = 0;
        if (loadTopicsOrder == null) {
            return 0;
        }
        for (Topic topic : loadTopicsOrder) {
            i += topic.getUnreadCount();
        }
        return i;
    }

    public int getUnreadAllChat() {
        int i = 0;
        for (Topic topic : Cache.getTinode().loadTopicsConversation()) {
            i += topic.getUnreadCount();
        }
        return i;
    }

    public int getUnreadChat(String str, int i, String str2) {
        return Cache.getTinode().getTopicChat(str, i, str2).getUnreadCount();
    }

    public static String integer2Money(long j) {
        if (j == -1) {
            return "/";
        }
        String format = new DecimalFormat("0.00").format(Math.round((float) j) / 100.0f);
        return "¥" + format;
    }

    public static String integer2Currency(long j) {
        return j == -1 ? "/" : new DecimalFormat("0.00").format(Math.round((float) j) / 100.0f);
    }

    public static String doubleFormat2(double d) {
        return new DecimalFormat("0.00").format(d);
    }

    public static double bigDecimalFormat(double d, int i, int i2) {
        return new BigDecimal(d).setScale(2, i2).doubleValue();
    }

    public static String integer1Float(long j) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        currencyInstance.setMaximumFractionDigits(1);
        currencyInstance.setRoundingMode(RoundingMode.UP);
        return currencyInstance.format(j);
    }

    public void forceOut() {
        jcLogout(null);
        AppManager.getInst().releaseAllAcitivities();
    }

    public static SimpleDateFormat getSimpleDateFormatyyyyMMddHHmm() {
        if (sdfyyyyMMddHHmm == null) {
            sdfyyyyMMddHHmm = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        }
        return sdfyyyyMMddHHmm;
    }

    public static SimpleDateFormat getSimpleDateFormatLONG() {
        if (sdfLong == null) {
            sdfLong = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return sdfLong;
    }

    public static SimpleDateFormat getSimpleDateFormatDATE() {
        if (sdfyyyyMMdd == null) {
            sdfyyyyMMdd = new SimpleDateFormat("yyyy-MM-dd");
        }
        return sdfyyyyMMdd;
    }

    public static SimpleDateFormat getSimpleDateFormatHHmm() {
        if (sdfHHmm == null) {
            sdfHHmm = new SimpleDateFormat("HH:mm");
        }
        return sdfHHmm;
    }

    public static SimpleDateFormat getSimpleDateFormatMMdd() {
        if (sdfMMdd == null) {
            sdfMMdd = new SimpleDateFormat(TIME_FORMAT_MMdd);
        }
        return sdfMMdd;
    }

    public static SimpleDateFormat getSimpleDateFormat(String str) {
        return new SimpleDateFormat(str);
    }

    public static Date stringToDate(String str, String str2) {
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String Time2TimeFTimeZone(String str) {
        Date stringToDate = stringToDate(str, "yyyy-MM-dd HH:mm:ss");
        if (stringToDate == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        stringToDate.setTime((stringToDate.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
        return simpleDateFormat.format(stringToDate);
    }

    public static String Time2TimeFTimeZoneFriendRequest(String str) {
        Date stringToDate = stringToDate(str, "yyyy-MM-dd HH:mm:ss");
        if (stringToDate == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        stringToDate.setTime((stringToDate.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
        return simpleDateFormat.format(stringToDate);
    }

    @TargetApi(26)
    public void sendNotification(Context context, String str) {
        if (context != null) {
            if (this.notification == null || System.currentTimeMillis() - this.notification.when >= 3000) {
                NotificationManager notificationManager = this.notificationManager;
                if (notificationManager != null) {
                    notificationManager.cancelAll();
                }
                NotificationChannel notificationChannel = null;
                if (Build.VERSION.SDK_INT >= 26) {
                    notificationChannel = new NotificationChannel(CHANNEL_ID, CHANEL_NAME, 3);
                    notificationChannel.enableLights(false);
                    notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
                    notificationChannel.setShowBadge(false);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    this.notification = new Notification.Builder(context, CHANNEL_ID).setContentTitle("你有新的消息,请注意查收。").setContentText("" + str).setWhen(System.currentTimeMillis()).setSmallIcon(C1908R.C1910drawable.jccore_logo).setSound(RingtoneManager.getDefaultUri(2)).build();
                } else {
                    this.notification = new NotificationCompat.Builder(context).setContentTitle("你有新的消息,请注意查收。").setContentText("" + str).setWhen(System.currentTimeMillis()).setSmallIcon(C1908R.C1910drawable.jccore_logo).setSound(RingtoneManager.getDefaultUri(2)).build();
                }
                this.notification.flags |= 16;
                this.notificationManager = (NotificationManager) context.getSystemService(TransferService.f7606c);
                if (Build.VERSION.SDK_INT >= 26) {
                    this.notificationManager.createNotificationChannel(notificationChannel);
                }
                this.notificationManager.notify(1, this.notification);
            }
        }
    }

    public void cleanNotification() {
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }

    public void richTextSub(SpannableString spannableString, String str, String str2, int i) {
        if (spannableString != null && str != null && str2 != null && str.contains(str2)) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(i), indexOf, str2.length() + indexOf, 17);
        }
    }

    public static Bundle getFileDetails(Context context, Uri uri) {
        long j;
        String str;
        String path;
        ContentResolver contentResolver = context.getContentResolver();
        String type = contentResolver.getType(uri);
        if (type == null) {
            type = getMimeType(uri);
        }
        String str2 = type;
        Cursor query = contentResolver.query(uri, null, null, null, null);
        if (query != null) {
            query.moveToFirst();
            str = query.getString(query.getColumnIndex("_display_name"));
            j = query.getLong(query.getColumnIndex("_size"));
            query.close();
        } else {
            str = null;
            j = 0;
        }
        if (j == 0 && (path = getPath(context, uri)) != null) {
            File file = new File(path);
            if (str == null) {
                str = file.getName();
            }
            j = file.length();
        }
        Bundle bundle = new Bundle();
        bundle.putString("mime", str2);
        bundle.putString("name", str);
        bundle.putLong("size", j);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.Bundle getFileDetails(android.content.Context r9, android.net.Uri r10, java.lang.String r11) {
        /*
            android.content.ContentResolver r0 = r9.getContentResolver()
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r1 = r0.getType(r10)
            if (r1 != 0) goto L13
            java.lang.String r1 = getMimeType(r10)
        L13:
            java.lang.String r2 = "mime"
            r6.putString(r2, r1)
            java.lang.String r7 = "_size"
            java.lang.String r8 = "_display_name"
            java.lang.String[] r2 = new java.lang.String[]{r8, r7}
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r10
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5)
            r1 = 0
            r3 = 0
            if (r0 == 0) goto L5b
            boolean r4 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L5b
            int r4 = r0.getColumnIndex(r8)     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = r0.getString(r4)     // Catch: java.lang.Throwable -> L47
            int r5 = r0.getColumnIndex(r7)     // Catch: java.lang.Throwable -> L47
            long r7 = r0.getLong(r5)     // Catch: java.lang.Throwable -> L47
            r3 = r4
            goto L5c
        L45:
            r9 = move-exception
            goto L4a
        L47:
            r9 = move-exception
            r3 = r9
            throw r3     // Catch: java.lang.Throwable -> L45
        L4a:
            if (r0 == 0) goto L5a
            if (r3 == 0) goto L57
            r0.close()     // Catch: java.lang.Throwable -> L52
            goto L5a
        L52:
            r10 = move-exception
            r3.addSuppressed(r10)
            goto L5a
        L57:
            r0.close()
        L5a:
            throw r9
        L5b:
            r7 = r1
        L5c:
            if (r0 == 0) goto L61
            r0.close()
        L61:
            r0 = -1
            java.lang.String r4 = "orientation"
            r6.putInt(r4, r0)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r11 == 0) goto L6c
            goto L70
        L6c:
            java.lang.String r11 = getPath(r9, r10)
        L70:
            if (r11 == 0) goto L87
            java.lang.String r9 = "path"
            r6.putString(r9, r11)
            java.io.File r9 = new java.io.File
            r9.<init>(r11)
            if (r3 != 0) goto L83
            java.lang.String r10 = r9.getName()
            r3 = r10
        L83:
            long r7 = r9.length()
        L87:
            java.lang.String r9 = "name"
            r6.putString(r9, r3)
            java.lang.String r9 = "size"
            r6.putLong(r9, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.JCCoreInterface.getFileDetails(android.content.Context, android.net.Uri, java.lang.String):android.os.Bundle");
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        switch (i) {
            case 1:
                return bitmap;
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
            default:
                return bitmap;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
            return createBitmap;
        } catch (OutOfMemoryError unused) {
            Log.e(TAG, "Out of memory while rotating bitmap");
        }
    }

    public static String getMimeType(Uri uri) {
        if (uri == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (singleton.hasExtension(fileExtensionFromUrl)) {
            return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static String getPath(Context context, Uri uri) {
        Uri uri2 = null;
        if (Build.VERSION.SDK_INT >= 19 && DocumentsContract.isDocumentUri(context, uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            String authority = uri.getAuthority();
            if (authority != null) {
                char c = 65535;
                int hashCode = authority.hashCode();
                if (hashCode != 320699453) {
                    if (hashCode != 596745902) {
                        if (hashCode == 1734583286 && authority.equals("com.android.providers.media.documents")) {
                            c = 2;
                        }
                    } else if (authority.equals("com.android.externalstorage.documents")) {
                        c = 0;
                    }
                } else if (authority.equals("com.android.providers.downloads.documents")) {
                    c = 1;
                }
                if (c == 0) {
                    String[] split = documentId.split(C16737c.f52579I);
                    if ("primary".equalsIgnoreCase(split[0])) {
                        return Environment.getExternalStorageDirectory() + "/" + split[1];
                    }
                } else if (c == 1) {
                    return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                } else {
                    if (c != 2) {
                        String str = TAG;
                        Log.d(str, "Unknown content authority " + uri.getAuthority());
                    } else {
                        String[] split2 = documentId.split(C16737c.f52579I);
                        String str2 = split2[0];
                        if ("image".equals(str2)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if ("video".equals(str2)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if ("audio".equals(str2)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        return getDataColumn(context, uri2, "_id=?", new String[]{split2[1]});
                    }
                }
            } else {
                String str3 = TAG;
                Log.d(str3, "URI has no content authority " + uri);
            }
        } else if (C16398a.f51310e.equalsIgnoreCase(uri.getScheme())) {
            if ("com.google.android.apps.photos.content".equals(uri.getAuthority())) {
                return uri.getLastPathSegment();
            }
            return getDataColumn(context, uri, null, null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    private static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    if (query != null) {
                        query.close();
                    }
                    return string;
                }
            } finally {
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (query != null) {
            query.close();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [co.tinode.tinodesdk.JCCoreInterface$10] */
    public static void saveBitmap(final Context context, final Bitmap bitmap) {
        if (bitmap != null) {
            new AsyncTask<Void, Integer, File>() { // from class: co.tinode.tinodesdk.JCCoreInterface.10
                File destFile;

                /* JADX INFO: Access modifiers changed from: protected */
                public File doInBackground(Void... voidArr) {
                    try {
                        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsoluteFile(), "Beauty");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        this.destFile = new File(file, System.currentTimeMillis() + C10723w.f36402a);
                        if (this.destFile.exists()) {
                            this.destFile.delete();
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(this.destFile);
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            }
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(this.destFile.getPath()))));
                    } catch (Exception e3) {
                        Log.e(JCCoreInterface.TAG, e3.getMessage());
                    }
                    return this.destFile;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                public void onPostExecute(File file) {
                    JCCoreApplication.showJcToast("保存成功");
                }

                /* JADX INFO: Access modifiers changed from: protected */
                public void onProgressUpdate(Integer... numArr) {
                    super.onProgressUpdate((Object[]) numArr);
                }
            }.execute(new Void[0]);
        }
    }

    public static ByteArrayInputStream bitmapToStream(Bitmap bitmap, String str) {
        Bitmap.CompressFormat compressFormat;
        if (DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG.equals(str)) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 70, byteArrayOutputStream);
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    public static LazyHeaders getLazyHeaders() {
        LazyHeaders lazyHeaders2 = lazyHeaders;
        if (lazyHeaders2 != null) {
            return lazyHeaders2;
        }
        LazyHeaders.Builder builder = new LazyHeaders.Builder();
        builder.addHeader("Origin", Cache.getTinode().getHttpOrigin());
        for (Map.Entry<String, String> entry : Cache.getTinode().getFileUploader().headers().entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        lazyHeaders = builder.build();
        return lazyHeaders;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public JCCoreInterface setChannelId(String str) {
        this.channelId = str;
        return this;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public JCCoreInterface setChannelName(String str) {
        this.channelName = str;
        return this;
    }

    public static Drafty draftyImage(String str, byte[] bArr, int i, int i2, String str2) {
        Drafty parseOrder = Drafty.parseOrder("", 1, ConstantUtils.PLACEHOLDER_STR_ONE);
        parseOrder.insertImage(0, str, bArr, i, i2, str2);
        return parseOrder;
    }

    public static Drafty draftyAttachment(String str, String str2, String str3, long j, byte[] bArr) {
        Drafty drafty = new Drafty();
        drafty.attachFile(str, bArr, str2, str3, j, 400, 300);
        return drafty;
    }

    public Topic getJcTopic(TopicData topicData) {
        return Cache.getTinode().getTopic(topicData);
    }

    public int getJcTopicUnread(Topic topic) {
        return topic.getUnreadCount();
    }

    public int jcNoteRead(Topic topic) {
        return topic.noteRead();
    }

    public void setJcTopicListener(Topic topic, Topic.JcTopicListener jcTopicListener) {
        topic.setListener(jcTopicListener);
    }

    public PromisedReply<ServerMessage> jcSubTopic(final Topic topic) {
        return topic.subscribe(null, topic.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.11
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                Topic topic2;
                if (serverMessage == null || serverMessage.ctrl == null || serverMessage.ctrl.code != 304 || (topic2 = topic) == null) {
                    return null;
                }
                return topic2.reSubscribe();
            }
        });
    }

    public PromisedReply<ServerMessage> jcLeaveTopic(Topic topic) {
        return topic.leave();
    }

    public void jcAttachMeTopic(Topic.JcTopicListener jcTopicListener) {
        Cache.getTinode().attachMeTopic(jcTopicListener);
    }

    public StoredMessageContainer getJcEarlierMsg(Topic topic, long j, int i) {
        return MessageDb.loadChatMessage(topic, j, i);
    }

    public void jcSendDraftyCustom(Topic topic, int i, Map<String, Object> map, JcSendListener jcSendListener) {
        if (i >= 1000) {
            map.put("msgType", Integer.valueOf(i));
            jcSendDrafty(topic, Drafty.parseChat(new Gson().toJson(map)), jcSendListener);
        } else if (jcSendListener != null) {
            jcSendListener.onMsgSendFail(-1L, "自定义消息类型编号必须大于等于1000");
        }
    }

    public void jcSendDrafty(final Topic topic, final Drafty drafty, final JcSendListener jcSendListener) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (topic != null && store != null && store.isReady()) {
            final long msgDraft = store.msgDraft(topic, drafty);
            if (jcSendListener != null) {
                jcSendListener.onMsgStore(msgDraft);
            }
            store.msgReady(topic, msgDraft, null);
            if (jcSendListener != null) {
                jcSendListener.onMsgSending(msgDraft);
            }
            topic.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.12
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    if (serverMessage.ctrl == null || serverMessage.ctrl.params == null || !serverMessage.ctrl.params.containsKey(TopicDb.COLUMN_NAME_SEQ)) {
                        JcSendListener jcSendListener2 = jcSendListener;
                        if (jcSendListener2 == null) {
                            return null;
                        }
                        jcSendListener2.onMsgSendFail(msgDraft, serverMessage.ctrl == null ? "发送失败" : serverMessage.ctrl.text);
                        return null;
                    }
                    Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                    if (obj instanceof Integer) {
                        topic.setContent(((Integer) obj).intValue(), drafty);
                        topic.setMsgTime(serverMessage.ctrl.f3985ts);
                        JcSendListener jcSendListener3 = jcSendListener;
                        if (jcSendListener3 == null) {
                            return null;
                        }
                        jcSendListener3.onMsgSended(msgDraft);
                        return null;
                    }
                    JcSendListener jcSendListener4 = jcSendListener;
                    if (jcSendListener4 == null) {
                        return null;
                    }
                    jcSendListener4.onMsgSendFail(msgDraft, serverMessage.ctrl.text);
                    return null;
                }
            });
        } else if (jcSendListener != null) {
            jcSendListener.onMsgSendFail(-1L, "操作失败，网络或服务器异常");
        }
    }

    public void jcSendDrafty(final Topic topic, final Drafty drafty, StoredMessage storedMessage, final JcSendListener jcSendListener) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (topic != null && store != null && store.isReady()) {
            final long msgDraft = store.msgDraft(topic, drafty);
            if (jcSendListener != null) {
                jcSendListener.onMsgStore(msgDraft);
            }
            store.msgReady(topic, msgDraft, null);
            if (jcSendListener != null) {
                jcSendListener.onMsgSending(msgDraft);
            }
            topic.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.13
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    if (serverMessage.ctrl == null || serverMessage.ctrl.params == null || !serverMessage.ctrl.params.containsKey(TopicDb.COLUMN_NAME_SEQ)) {
                        JcSendListener jcSendListener2 = jcSendListener;
                        if (jcSendListener2 == null) {
                            return null;
                        }
                        jcSendListener2.onMsgSendFail(msgDraft, serverMessage.ctrl == null ? "发送失败" : serverMessage.ctrl.text);
                        return null;
                    }
                    Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                    if (obj instanceof Integer) {
                        topic.setContent(((Integer) obj).intValue(), drafty);
                        topic.setMsgTime(serverMessage.ctrl.f3985ts);
                        JcSendListener jcSendListener3 = jcSendListener;
                        if (jcSendListener3 == null) {
                            return null;
                        }
                        jcSendListener3.onMsgSended(msgDraft);
                        return null;
                    }
                    JcSendListener jcSendListener4 = jcSendListener;
                    if (jcSendListener4 == null) {
                        return null;
                    }
                    long j = msgDraft;
                    jcSendListener4.onMsgSendFail(j, "" + serverMessage.ctrl.text);
                    return null;
                }
            });
        } else if (jcSendListener != null) {
            jcSendListener.onMsgSendFail(-1L, "操作失败，网络或服务器异常");
        }
    }

    public void jcSendText(Topic topic, String str, StoredMessage storedMessage, JcSendListener jcSendListener) {
        Drafty parseChat = Drafty.parseChat(1, str);
        parseChat.attachEnt(SpanFormatter.parseReply(storedMessage));
        jcSendDrafty(topic, parseChat, jcSendListener);
    }

    public void jcSendImage(Context context, final Topic topic, String str, boolean z, final StoredMessage storedMessage, final JcSendListener jcSendListener) {
        if (z) {
            getInstance().jcUpload(context, str, new JcUploadListener() { // from class: co.tinode.tinodesdk.JCCoreInterface.14
                @Override // co.tinode.tinodesdk.listener.JcUploadListener
                public void onUploadSuccess(int i, Drafty drafty) {
                    JCCoreInterface.this.jcSendDrafty(topic, drafty, storedMessage, jcSendListener);
                }

                @Override // co.tinode.tinodesdk.listener.JcUploadListener
                public void onUploadfail(int i, String str2) {
                    JcSendListener jcSendListener2 = jcSendListener;
                    if (jcSendListener2 != null) {
                        jcSendListener2.onMsgSendFail(-1L, "" + i + i);
                    }
                }
            });
        } else {
            jcSendImage(context, topic, str, 1, 3, storedMessage, jcSendListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jcSendImage(final Context context, final Topic topic, String str, final int i, int i2, final StoredMessage storedMessage, final JcSendListener jcSendListener) {
        File file = new File(str);
        if (context == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
            if (jcSendListener != null) {
                jcSendListener.onMsgSendFail(-1L, "文件不存在");
                return;
            }
            return;
        }
        Luban.compress(context, new File(str)).putGear(i2).setMaxSize(140).setMaxWidth(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE).setMaxHeight(800).launch(new OnCompressListener() { // from class: co.tinode.tinodesdk.JCCoreInterface.15
            @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
            public void onStart() {
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [co.tinode.tinodesdk.JCCoreInterface$15$1] */
            @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
            public void onSuccess(final File file2) {
                int i3;
                long length = file2.length() / 1024;
                if (length <= 140 || (i3 = i) >= 4) {
                    if (i <= 3 || length <= 140) {
                        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tinodesdk.JCCoreInterface.15.1
                            @Override // android.os.AsyncTask
                            protected Object doInBackground(Object[] objArr) {
                                JCCoreInterface.this.jcSaveFile(context, topic, Uri.fromFile(file2), storedMessage, jcSendListener);
                                return null;
                            }
                        }.execute(new Object[0]);
                        return;
                    }
                    JcSendListener jcSendListener2 = jcSendListener;
                    if (jcSendListener2 != null) {
                        jcSendListener2.onMsgSendFail(-1L, "图片文件超出最大限制");
                    }
                } else if (i3 == 1) {
                    JCCoreInterface.this.jcSendImage(context, topic, file2.getPath(), i + 1, 1, storedMessage, jcSendListener);
                } else {
                    JCCoreInterface.this.jcSendImage(context, topic, file2.getPath(), i + 1, 4, storedMessage, jcSendListener);
                }
            }

            @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
            public void onError(Throwable th) {
                Log.e("luban", "onError" + th.toString());
                JcSendListener jcSendListener2 = jcSendListener;
                if (jcSendListener2 != null) {
                    jcSendListener2.onMsgSendFail(-1L, "图片文件压缩失败");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jcSaveFile(Context context, final Topic topic, Uri uri, StoredMessage storedMessage, final JcSendListener jcSendListener) {
        SqlStore store = BaseDb.getInstance().getStore();
        if (context != null && topic != null && topic.isAttached() && store != null && store.isReady()) {
            try {
                Bundle fileDetails = getFileDetails(context, uri);
                String string = fileDetails.getString("name");
                long j = fileDetails.getLong("size");
                String string2 = fileDetails.getString("mime");
                if (j == 0) {
                    String str = TAG;
                    Log.d(str, "File size is zero " + uri);
                    if (jcSendListener != null) {
                        jcSendListener.onMsgSendFail(-1L, "图片文件不存在或文件为空");
                        return;
                    }
                    return;
                }
                InputStream openInputStream = context.getContentResolver().openInputStream(uri);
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
                final Drafty draftyImage = draftyImage(string2, byteArray, options.outWidth, options.outHeight, string);
                if (storedMessage != null) {
                    draftyImage.attachEnt(SpanFormatter.parseReply(storedMessage));
                }
                final long msgDraft = store.msgDraft(topic, draftyImage);
                if (jcSendListener != null) {
                    jcSendListener.onMsgStore(msgDraft);
                }
                store.msgReady(topic, msgDraft, null);
                if (jcSendListener != null) {
                    jcSendListener.onMsgSending(msgDraft);
                }
                topic.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.16
                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                        if (serverMessage.ctrl == null || serverMessage.ctrl.params == null || !serverMessage.ctrl.params.containsKey(TopicDb.COLUMN_NAME_SEQ)) {
                            JcSendListener jcSendListener2 = jcSendListener;
                            if (jcSendListener2 == null) {
                                return null;
                            }
                            jcSendListener2.onMsgSendFail(-1L, serverMessage.ctrl == null ? "发送失败" : serverMessage.ctrl.text);
                            return null;
                        }
                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                        if (obj instanceof Integer) {
                            topic.setContent(((Integer) obj).intValue(), draftyImage);
                            topic.setMsgTime(serverMessage.ctrl.f3985ts);
                            JcSendListener jcSendListener3 = jcSendListener;
                            if (jcSendListener3 == null) {
                                return null;
                            }
                            jcSendListener3.onMsgSended(msgDraft);
                            return null;
                        }
                        JcSendListener jcSendListener4 = jcSendListener;
                        if (jcSendListener4 == null) {
                            return null;
                        }
                        jcSendListener4.onMsgSendFail(-1L, "" + serverMessage.ctrl.text);
                        return null;
                    }
                });
                if (openInputStream != null) {
                    openInputStream.close();
                }
                byteArrayOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
                if (jcSendListener != null) {
                    jcSendListener.onMsgSendFail(-1L, "发送异常");
                }
            }
        } else if (jcSendListener != null) {
            jcSendListener.onMsgSendFail(-1L, "操作失败，网络或服务器异常");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [co.tinode.tinodesdk.JCCoreInterface$17] */
    public void jcUpload(final Context context, final String str, final JcUploadListener jcUploadListener) {
        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tinodesdk.JCCoreInterface.17
            @Override // android.os.AsyncTask
            protected Object doInBackground(Object[] objArr) {
                JCCoreInterface.this.jcUploadTinode(context, str, jcUploadListener);
                return null;
            }
        }.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7 A[Catch: IOException -> 0x00df, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x00df, blocks: (B:20:0x007a, B:27:0x0094, B:30:0x009e, B:46:0x00c1, B:53:0x00d7), top: B:106:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011f A[Catch: IOException -> 0x0116, TryCatch #2 {IOException -> 0x0116, blocks: (B:61:0x0104, B:66:0x011f, B:68:0x0125), top: B:101:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0142 A[Catch: IOException -> 0x01b9, TryCatch #0 {IOException -> 0x01b9, blocks: (B:70:0x0131, B:72:0x0142, B:77:0x014d, B:78:0x017e, B:80:0x0184, B:81:0x0189, B:83:0x01a5, B:85:0x01ac, B:87:0x01b5), top: B:97:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d A[Catch: IOException -> 0x01b9, TryCatch #0 {IOException -> 0x01b9, blocks: (B:70:0x0131, B:72:0x0142, B:77:0x014d, B:78:0x017e, B:80:0x0184, B:81:0x0189, B:83:0x01a5, B:85:0x01ac, B:87:0x01b5), top: B:97:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b5 A[Catch: IOException -> 0x01b9, TRY_LEAVE, TryCatch #0 {IOException -> 0x01b9, blocks: (B:70:0x0131, B:72:0x0142, B:77:0x014d, B:78:0x017e, B:80:0x0184, B:81:0x0189, B:83:0x01a5, B:85:0x01ac, B:87:0x01b5), top: B:97:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void jcUploadTinode(android.content.Context r20, java.lang.String r21, co.tinode.tinodesdk.listener.JcUploadListener r22) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.JCCoreInterface.jcUploadTinode(android.content.Context, java.lang.String, co.tinode.tinodesdk.listener.JcUploadListener):void");
    }

    public static boolean checkBankCard(String str) {
        char bankCardCheckCode;
        return str != null && str.length() >= 16 && str.length() <= 19 && (bankCardCheckCode = getBankCardCheckCode(str.substring(0, str.length() - 1))) != 'N' && str.charAt(str.length() - 1) == bankCardCheckCode;
    }

    public static char getBankCardCheckCode(String str) {
        if (str == null || str.trim().length() == 0 || !str.matches("\\d+")) {
            return 'N';
        }
        char[] charArray = str.trim().toCharArray();
        int length = charArray.length - 1;
        int i = 0;
        int i2 = 0;
        while (length >= 0) {
            int i3 = charArray[length] - '0';
            if (i2 % 2 == 0) {
                int i4 = i3 * 2;
                i3 = (i4 % 10) + (i4 / 10);
            }
            i += i3;
            length--;
            i2++;
        }
        int i5 = i % 10;
        if (i5 == 0) {
            return '0';
        }
        return (char) ((10 - i5) + 48);
    }

    public void jcNewTopic(final TopicData topicData, final JcOperateListener jcOperateListener) {
        Topic topic = Cache.getTinode().getTopic(topicData);
        if (topic == null) {
            Cache.getTinode();
            Tinode.newTopicTmp(topicData, null).subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.19
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    JCCoreInterface.this.waitingMeta(topicData, jcOperateListener);
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.20
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply<ServerMessage> onFailure(Exception exc) throws Exception {
                    if (exc instanceof ServerResponseException) {
                        ServerResponseException serverResponseException = (ServerResponseException) exc;
                        JcOperateListener jcOperateListener2 = jcOperateListener;
                        if (jcOperateListener2 == null) {
                            return null;
                        }
                        jcOperateListener2.onJcError(-1, serverResponseException.getMessage());
                        return null;
                    }
                    JcOperateListener jcOperateListener3 = jcOperateListener;
                    if (jcOperateListener3 == null) {
                        return null;
                    }
                    jcOperateListener3.onJcError(-1, "创建会话失败");
                    return null;
                }
            });
            return;
        }
        jcOperateListener.onJcSuccess(1, topic);
    }

    public void waitingMeta(final TopicData topicData, final JcOperateListener jcOperateListener) {
        Timer timer = this.metaTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.metaTimer = new Timer();
        this.metaTimer.schedule(new TimerTask() { // from class: co.tinode.tinodesdk.JCCoreInterface.21
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                PrintStream printStream = System.out;
                printStream.println("定时器" + ((int) JCCoreInterface.times));
                Topic topic = Cache.getTinode().getTopic(topicData);
                if (topic != null) {
                    jcOperateListener.onJcSuccess(1, topic);
                    if (JCCoreInterface.this.metaTimer != null) {
                        JCCoreInterface.this.metaTimer.cancel();
                        return;
                    }
                    return;
                }
                if (JCCoreInterface.times >= 9) {
                    JCCoreInterface.this.metaTimer.cancel();
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 != null) {
                        jcOperateListener2.onJcError(-1, "创建会话失败");
                    }
                }
                JCCoreInterface.times = (byte) (JCCoreInterface.times + 1);
            }
        }, 1000L, 1000L);
    }

    public void jcDeleteTopic(final Topic topic, final JcOperateListener jcOperateListener) {
        if (topic.isChatSystemType()) {
            topic.delConversation().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.22
                public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) throws Exception {
                    topic.removeContent();
                    topic.leave();
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 == null) {
                        return null;
                    }
                    jcOperateListener2.onJcSuccess(1, "删除会话成功");
                    return null;
                }
            }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.23
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<PromisedMessage> onFailure(E e) throws Exception {
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 == null) {
                        return null;
                    }
                    jcOperateListener2.onJcError(-1, "删除会话失败");
                    return null;
                }
            });
        } else {
            topic.delConversation().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.24
                public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) throws Exception {
                    topic.noteReadStore();
                    topic.removeContent();
                    topic.leave();
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 == null) {
                        return null;
                    }
                    jcOperateListener2.onJcSuccess(1, "删除会话成功");
                    return null;
                }
            }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: co.tinode.tinodesdk.JCCoreInterface.25
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply<PromisedMessage> onFailure(Exception exc) throws Exception {
                    if (!(exc instanceof ServerResponseException)) {
                        JcOperateListener jcOperateListener2 = jcOperateListener;
                        if (jcOperateListener2 == null) {
                            return null;
                        }
                        jcOperateListener2.onJcError(-1, exc.getMessage());
                        return null;
                    } else if (((ServerResponseException) exc).getCode() == 404) {
                        topic.noteReadStore();
                        topic.removeContent();
                        Cache.getTinode().unregisterTopic(topic);
                        JcOperateListener jcOperateListener3 = jcOperateListener;
                        if (jcOperateListener3 == null) {
                            return null;
                        }
                        jcOperateListener3.onJcError(-1, "删除会话失败");
                        return null;
                    } else {
                        JcOperateListener jcOperateListener4 = jcOperateListener;
                        if (jcOperateListener4 == null) {
                            return null;
                        }
                        jcOperateListener4.onJcError(-1, exc.getMessage());
                        return null;
                    }
                }
            });
        }
    }

    public List<Topic> getJcConversationList() {
        return Cache.getTinode().loadTopicsConversation();
    }

    public int getJcConversationUnread() {
        int i = 0;
        for (Topic topic : getJcConversationList()) {
            i += topic.getUnreadCount();
        }
        return i;
    }
}
