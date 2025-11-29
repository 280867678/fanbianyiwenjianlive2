package co.tinode.tinodesdk;

import android.util.Log;
import co.tinode.tinodesdk.Connection;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.AuthScheme;
import co.tinode.tinodesdk.model.ClientMessage;
import co.tinode.tinodesdk.model.Credential;
import co.tinode.tinodesdk.model.Description;
import co.tinode.tinodesdk.model.MetaSetDesc;
import co.tinode.tinodesdk.model.MsgClientAcc;
import co.tinode.tinodesdk.model.MsgClientDel;
import co.tinode.tinodesdk.model.MsgClientGet;
import co.tinode.tinodesdk.model.MsgClientHi;
import co.tinode.tinodesdk.model.MsgClientLeave;
import co.tinode.tinodesdk.model.MsgClientLogin;
import co.tinode.tinodesdk.model.MsgClientNote;
import co.tinode.tinodesdk.model.MsgClientPub;
import co.tinode.tinodesdk.model.MsgClientSet;
import co.tinode.tinodesdk.model.MsgClientSub;
import co.tinode.tinodesdk.model.MsgGetMeta;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.MsgSetMeta;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredTopic;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.p117c.p118a.p119a.C3819ag;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public class Tinode {
    private static final String LIBRARY = "tindroid/0.15";
    protected static final String NOTE_KP = "kp";
    private static final long NOTE_KP_DELAY = 3000;
    protected static final String NOTE_READ = "read";
    protected static final String NOTE_RECV = "recv";
    private static final long NOTE_RECV_DELAY = 300;
    public static final String NULL_VALUE = "␡";
    private static final String PROTOVERSION = "0";
    private static final String TAG = "Tinode";
    public static final String TOPIC_FND = "fnd";
    public static final String TOPIC_GRP_PREFIX = "grp";
    public static final String TOPIC_ME = "me";
    public static final String TOPIC_NEW = "new";
    public static final String TOPIC_USR_PREFIX = "usr";
    public static final String USER_NEW = "new";
    private static final String VERSION = "0.15";
    private String mApiKey;
    private String mAppName;
    private String mAuthToken;
    private Date mAuthTokenExpires;
    private boolean mAutologin;
    private boolean mConnAuth;
    private Connection mConnection;
    private JavaType mDefaultTypeOfMetaPacket;
    private String mDeviceToken;
    private ConcurrentMap<String, PromisedReply<ServerMessage>> mFutures;
    private String mLanguage;
    private EventListener mListener;
    private LoginCredentials mLoginCredentials;
    private MimeTypeResolver mMimeResolver;
    private int mMsgId;
    private String mMyUid;
    private transient int mNameCounter;
    private String mOsVersion;
    private int mPacketCount;
    private String mServerBuild;
    private String mServerHost;
    private String mServerVersion;
    private Storage mStore;
    private long mTimeAdjustment;
    private HashMap<String, Topic> mTopics;
    private boolean mTopicsLoaded;
    private HashMap<Topic.TopicType, JavaType> mTypeOfMetaPacket;
    private boolean mUseTLS;
    private HashMap<String, User> mUsers;
    private Map<String, String> userStatus;
    private static ObjectMapper sJsonMapper = new ObjectMapper();
    protected static SimpleDateFormat sDateFormat = new RFC3339Format();
    protected static TypeFactory sTypeFactory = sJsonMapper.getTypeFactory();

    /* loaded from: classes2.dex */
    public enum ChatType {
        TYPE_TINODE,
        TYPE_ORDER,
        TYPE_SINGLE_CHAT
    }

    /* loaded from: classes3.dex */
    public static class EventListener {
        public void onConnect(int i, String str, Map<String, Object> map) {
        }

        public void onCtrlMessage(MsgServerCtrl msgServerCtrl) {
        }

        public void onDataMessage(MsgServerData msgServerData) {
        }

        public void onDisconnect(boolean z, int i, String str) {
        }

        public void onInfoMessage(MsgServerInfo msgServerInfo) {
        }

        public void onLogin(int i, String str) {
        }

        public void onMessage(ServerMessage serverMessage) {
        }

        public void onMetaMessage(MsgServerMeta msgServerMeta) {
        }

        public void onPresMessage(MsgServerPres msgServerPres) {
        }

        public void onRawMessage(String str) {
        }
    }

    /* loaded from: classes3.dex */
    public interface MimeTypeResolver {
        JavaType resolve(String str);
    }

    /* loaded from: classes3.dex */
    public interface TopicFilter<T extends Topic> {
        boolean isIncluded(T t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static long getKeyPressDelay() {
        return NOTE_KP_DELAY;
    }

    public static String getUnionKkeyNormal(String str) {
        return str;
    }

    static {
        sJsonMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        sJsonMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        sJsonMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        sJsonMapper.setDateFormat(sDateFormat);
    }

    public Tinode(String str, String str2, Storage storage, EventListener eventListener) {
        this.mDefaultTypeOfMetaPacket = null;
        this.mMimeResolver = null;
        this.mServerHost = null;
        this.mDeviceToken = null;
        this.mLanguage = null;
        this.mConnection = null;
        this.mConnAuth = false;
        this.mServerVersion = null;
        this.mServerBuild = null;
        this.mAutologin = false;
        this.mLoginCredentials = null;
        this.mMyUid = null;
        this.mAuthToken = null;
        this.mAuthTokenExpires = null;
        this.mNameCounter = 0;
        this.mTopicsLoaded = false;
        this.mTimeAdjustment = 0L;
        this.mAppName = str;
        this.mOsVersion = System.getProperty("os.version");
        this.mApiKey = str2;
        this.mListener = eventListener;
        this.mTypeOfMetaPacket = new HashMap<>();
        this.mFutures = new ConcurrentHashMap(16, 0.75f, 4);
        this.mTopics = new HashMap<>();
        this.mUsers = new HashMap<>();
        this.userStatus = new HashMap();
        this.mStore = storage;
        Storage storage2 = this.mStore;
        if (storage2 != null) {
            this.mMyUid = storage2.getMyUid();
            this.mDeviceToken = this.mStore.getDeviceToken();
        }
        loadTopics();
        loadUserAll();
    }

    public Tinode(String str, String str2, EventListener eventListener) {
        this(str, str2, null, eventListener);
    }

    public Tinode(String str, String str2) {
        this(str, str2, null);
    }

    public static TypeFactory getTypeFactory() {
        return sTypeFactory;
    }

    public static ObjectMapper getJsonMapper() {
        return sJsonMapper;
    }

    public static boolean isNull(Object obj) {
        return (obj instanceof String) && obj.equals(NULL_VALUE);
    }

    public static String jsonSerialize(Object obj) throws JsonProcessingException {
        return sJsonMapper.writeValueAsString(obj);
    }

    public static <T> T jsonDeserialize(String str, String str2) {
        try {
            return (T) sJsonMapper.readValue(str, sTypeFactory.constructFromCanonical(str2));
        } catch (IOException unused) {
            return null;
        }
    }

    public EventListener setListener(EventListener eventListener) {
        EventListener eventListener2 = this.mListener;
        this.mListener = eventListener;
        return eventListener2;
    }

    public void removeListener(EventListener eventListener) {
        EventListener eventListener2 = this.mListener;
        if (eventListener2 != null && eventListener != null && eventListener == eventListener2) {
            this.mListener = null;
        }
    }

    public void setOsString(String str) {
        this.mOsVersion = str;
    }

    public boolean loadTopics() {
        Topic[] topicArr;
        Storage storage = this.mStore;
        if (storage != null && storage.isReady() && !this.mTopicsLoaded && (topicArr = this.mStore.topicGetAll(this)) != null) {
            for (Topic topic : topicArr) {
                topic.setStorage(this.mStore);
                StoredTopic storedTopic = (StoredTopic) topic.getLocal();
                if (!JCCoreHttpInterface.isNull(topic.getOrderId())) {
                    this.mTopics.put(getUnionKkeyOrder(topic.getName(), topic.getOrderId()), topic);
                } else if (!JCCoreHttpInterface.isNull(topic.getWorkOrderId())) {
                    this.mTopics.put(getUnionKkeyWork(topic.getName(), topic.getWorkOrderId()), topic);
                } else {
                    this.mTopics.put(getUnionKkeyNormal(topic.getName()), topic);
                }
            }
            this.mTopicsLoaded = true;
        }
        return this.mTopicsLoaded;
    }

    public static String getUnionKkeyOrder(String str, String str2) {
        return getUnionKkeyOrderPre(str) + str2;
    }

    public static String getUnionKkeyOrderPre(String str) {
        return str + "@";
    }

    public static String getUnionKkeyWork(String str, String str2) {
        return getUnionKkeyWorkPre(str) + str2;
    }

    public static String getUnionKkeyWorkPre(String str) {
        return str + "#";
    }

    public static String getUnionKkeyWorkTail(String str) {
        return "#" + str;
    }

    public List<Topic> loadTopicsConversation() {
        StoredMessage loadNewlyMessage;
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str : hashMap.keySet()) {
            Topic topic = this.mTopics.get(str);
            if (topic.isChatType() || topic.isChatSystemType() || (topic.isGrpType() && !topic.isChatWorldType())) {
                if (topic.getNewlyMessage() != null) {
                    if (topic.getMsgTime() == null && (loadNewlyMessage = MessageDb.loadNewlyMessage(topic)) != null) {
                        topic.setMsgTime(loadNewlyMessage.f3987ts);
                    }
                    arrayList.add(topic);
                }
            }
        }
        return arrayList;
    }

    public List<Topic> loadTopicsOrder() {
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str : hashMap.keySet()) {
            if (str.contains("@")) {
                arrayList.add(this.mTopics.get(str));
            }
        }
        return arrayList;
    }

    public List<Topic> loadTopicsWork() {
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str : hashMap.keySet()) {
            if (str.contains("#")) {
                arrayList.add(this.mTopics.get(str));
            }
        }
        return arrayList;
    }

    public List<Topic> loadTopicsNormal() {
        if (this.mTopics == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.mTopics.keySet()) {
            if (!str.contains("@") || !str.contains("^3^") || !str.contains("#")) {
                arrayList.add(this.mTopics.get(str));
            }
        }
        return arrayList;
    }

    public PromisedReply<ServerMessage> connect(String str, boolean z) throws URISyntaxException, IOException {
        this.mUseTLS = z;
        Connection connection = this.mConnection;
        if (connection != null && connection.isConnected()) {
            return new PromisedReply<>((ServerMessage) null);
        }
        this.mServerHost = str;
        this.mMsgId = ((int) (Math.random() * 65535.0d)) + 65535;
        final PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "wss://" : "ws://");
        sb.append(this.mServerHost);
        sb.append("/v");
        sb.append("0");
        sb.append("/");
        this.mConnection = new Connection(new URI(sb.toString()), this.mApiKey, new Connection.WsListener() { // from class: co.tinode.tinodesdk.Tinode.1
            @Override // co.tinode.tinodesdk.Connection.WsListener
            protected void onConnect(boolean z2) {
                try {
                    PromisedReply<ServerMessage> thenApply = Tinode.this.hello().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.1.1
                        public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                            if (!promisedReply.isDone()) {
                                promisedReply.resolve(serverMessage);
                            }
                            Tinode.this.mTimeAdjustment = serverMessage.ctrl.f3985ts.getTime() - new Date().getTime();
                            if (Tinode.this.mStore != null) {
                                Tinode.this.mStore.setTimeAdjustment(Tinode.this.mTimeAdjustment);
                            }
                            if (Tinode.this.mListener == null) {
                                return null;
                            }
                            Tinode.this.mListener.onConnect(serverMessage.ctrl.code, serverMessage.ctrl.text, serverMessage.ctrl.params);
                            return null;
                        }
                    }, null);
                    if (Tinode.this.mAutologin && Tinode.this.mLoginCredentials != null) {
                        thenApply.thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.1.2
                            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                                Tinode.this.login(Tinode.this.mLoginCredentials.scheme, Tinode.this.mLoginCredentials.secret, null);
                                return null;
                            }
                        }, null);
                    }
                } catch (NotConnectedException unused) {
                    Log.d("Tinode", "NotConnectedException in autoreconnect");
                } catch (Exception e) {
                    Log.i("Tinode", "Exception in Connection.onConnect: ", e);
                }
            }

            @Override // co.tinode.tinodesdk.Connection.WsListener
            protected void onMessage(String str2) {
                try {
                    Tinode.this.dispatchPacket(str2);
                } catch (Exception e) {
                    Log.e("Tinode", "Exception in dispatchPacket: ", e);
                }
            }

            @Override // co.tinode.tinodesdk.Connection.WsListener
            protected void onDisconnect(boolean z2, int i, String str2) {
                Tinode.this.handleDisconnect(z2, -i, str2);
            }

            @Override // co.tinode.tinodesdk.Connection.WsListener
            protected void onError(Exception exc) {
                Tinode.this.handleDisconnect(true, 0, exc.getMessage());
                if (!promisedReply.isDone()) {
                    try {
                        promisedReply.reject(exc);
                    } catch (Exception unused) {
                    }
                }
            }
        });
        this.mConnection.connect(true);
        return promisedReply;
    }

    public void networkProbe() {
        this.mConnection.send("1");
    }

    public URL getBaseUrl() throws MalformedURLException {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mUseTLS ? "https://" : "http://");
        sb.append(this.mServerHost);
        sb.append("/v");
        sb.append("0");
        sb.append("/");
        return new URL(sb.toString());
    }

    public String getBaseUrlStr() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mUseTLS ? "https://" : "http://");
        sb.append(this.mServerHost);
        sb.append("/");
        return sb.toString();
    }

    public String getHttpOrigin() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mUseTLS ? "https://" : "http://");
        sb.append(this.mServerHost);
        return sb.toString();
    }

    public boolean reconnectNow() throws IOException {
        Connection connection = this.mConnection;
        if (connection == null || connection.isConnected()) {
            return false;
        }
        this.mConnection.connect(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDisconnect(boolean z, int i, String str) {
        for (String str2 : this.mFutures.keySet()) {
            PromisedReply<ServerMessage> remove = this.mFutures.remove(str2);
            if (remove != null) {
                try {
                    remove.reject(new ServerResponseException(404, "网络连接失败", "error"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        this.mFutures.clear();
        this.mConnAuth = false;
        this.mServerBuild = null;
        this.mServerVersion = null;
        for (Topic topic : this.mTopics.values()) {
            topic.topicLeft(false, 503, "disconnected");
        }
        EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onDisconnect(z, i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchPacket(String str) throws Exception {
        Topic topic;
        PromisedReply<ServerMessage> remove;
        if (str != null && !str.equals("")) {
            Log.d("Tinode", "in: " + str);
            this.mPacketCount = this.mPacketCount + 1;
            EventListener eventListener = this.mListener;
            if (eventListener != null) {
                eventListener.onRawMessage(str);
            }
            if (str.length() != 1 || str.charAt(0) != '0') {
                ServerMessage parseServerMessageFromJson = parseServerMessageFromJson(str);
                if (parseServerMessageFromJson == null) {
                    Log.i("Tinode", "Failed to parse packet");
                    return;
                }
                EventListener eventListener2 = this.mListener;
                if (eventListener2 != null) {
                    eventListener2.onMessage(parseServerMessageFromJson);
                }
                if (parseServerMessageFromJson.ctrl != null) {
                    EventListener eventListener3 = this.mListener;
                    if (eventListener3 != null) {
                        eventListener3.onCtrlMessage(parseServerMessageFromJson.ctrl);
                    }
                    if (parseServerMessageFromJson.ctrl.f3984id != null && (remove = this.mFutures.remove(parseServerMessageFromJson.ctrl.f3984id)) != null) {
                        if (parseServerMessageFromJson.ctrl.code < 200 || parseServerMessageFromJson.ctrl.code >= 400) {
                            remove.reject(new ServerResponseException(parseServerMessageFromJson.ctrl.code, parseServerMessageFromJson.ctrl.text, parseServerMessageFromJson.ctrl.getStringParam("what")));
                        } else {
                            remove.resolve(parseServerMessageFromJson);
                        }
                    }
                } else if (parseServerMessageFromJson.meta != null) {
                    TopicData meta2Object = TopicData.meta2Object(parseServerMessageFromJson.meta);
                    if (meta2Object.topicType == TopicData.EnumC2011TT.ME || meta2Object.topicType == TopicData.EnumC2011TT.MALL || meta2Object.topicType == TopicData.EnumC2011TT.AGENTCHAT || meta2Object.topicType == TopicData.EnumC2011TT.CUSTOMER || meta2Object.topicType == TopicData.EnumC2011TT.CHATGROUP || meta2Object.topicType == TopicData.EnumC2011TT.CHAT || meta2Object.topicType == TopicData.EnumC2011TT.UNKNOW) {
                        Topic topic2 = getTopic(meta2Object);
                        if (topic2 == null && meta2Object.topicType != TopicData.EnumC2011TT.UNKNOW) {
                            topic2 = maybeCreateTopic(parseServerMessageFromJson.meta, meta2Object);
                            if (topic2.isCustomerType()) {
                                maybeUpdateCustomerStoredTopic(topic2);
                            }
                        }
                        if (topic2 != null) {
                            topic2.routeMeta(parseServerMessageFromJson.meta);
                            EventListener eventListener4 = this.mListener;
                            if (eventListener4 != null) {
                                eventListener4.onMetaMessage(parseServerMessageFromJson.meta);
                            }
                        } else {
                            Log.e("pkt.meta", "topic 空");
                        }
                        resolveWithPacket(parseServerMessageFromJson.meta.f3988id, parseServerMessageFromJson);
                    }
                } else if (parseServerMessageFromJson.data != null) {
                    TopicData data2Object = TopicData.data2Object(parseServerMessageFromJson.data);
                    Topic topic3 = getTopic(data2Object);
                    if (topic3 != null) {
                        topic3.routeData(parseServerMessageFromJson.data);
                    } else if (data2Object.topicType == TopicData.EnumC2011TT.CUSTOMER) {
                        Topic topicWork = Cache.getTinode().getTopicWork(data2Object.topicName, data2Object.workOrderId);
                        topicWork.setSeq(2);
                        registerTopic(topicWork);
                        MsgServerPres msgServerPres = new MsgServerPres();
                        msgServerPres.workOrderId = parseServerMessageFromJson.data.workOrderId;
                        msgServerPres.what = "msg";
                        msgServerPres.topic = TOPIC_ME;
                        msgServerPres.src = parseServerMessageFromJson.data.topic;
                        msgServerPres.seq = Integer.valueOf(parseServerMessageFromJson.data.seq);
                        msgServerPres.content = parseServerMessageFromJson.data.content;
                        topicWork.routePres(msgServerPres);
                    } else {
                        Log.e("pkt.data", "为空");
                    }
                    EventListener eventListener5 = this.mListener;
                    if (eventListener5 != null) {
                        eventListener5.onDataMessage(parseServerMessageFromJson.data);
                    }
                    resolveWithPacket(parseServerMessageFromJson.data.f3986id, parseServerMessageFromJson);
                } else if (parseServerMessageFromJson.pres != null) {
                    Topic topic4 = getTopic(TopicData.presTopic2Object(parseServerMessageFromJson.pres));
                    if (topic4 != null) {
                        topic4.routePres(parseServerMessageFromJson.pres);
                        if (TOPIC_ME.equals(parseServerMessageFromJson.pres.topic) && (Topic.getTopicTypeByName(parseServerMessageFromJson.pres.src) == Topic.TopicType.P2P || Topic.getTopicTypeByName(parseServerMessageFromJson.pres.src) == Topic.TopicType.GRP)) {
                            Topic topic5 = getTopic(TopicData.pres2Object(parseServerMessageFromJson.pres));
                            if (topic5 != null) {
                                topic5.routePres(parseServerMessageFromJson.pres);
                            } else {
                                Log.e("pkt.pres", "为空");
                            }
                        }
                    }
                    if (parseServerMessageFromJson.pres.what.equals("on") || parseServerMessageFromJson.pres.what.equals("off")) {
                        updateTopicOnline(parseServerMessageFromJson.pres.src, parseServerMessageFromJson.pres.what);
                        for (Topic topic6 : getTopicListByName(parseServerMessageFromJson.pres.src)) {
                            topic6.setOnline(parseServerMessageFromJson.pres.what.equals("on"));
                        }
                    }
                    EventListener eventListener6 = this.mListener;
                    if (eventListener6 != null) {
                        eventListener6.onPresMessage(parseServerMessageFromJson.pres);
                    }
                } else if (parseServerMessageFromJson.info != null) {
                    if (!JCCoreHttpInterface.isNull(parseServerMessageFromJson.info.orderId)) {
                        topic = getTopicOrder(parseServerMessageFromJson.info.topic, parseServerMessageFromJson.info.orderId);
                    } else if (!JCCoreHttpInterface.isNull(parseServerMessageFromJson.info.workOrderId)) {
                        topic = getTopicWork(parseServerMessageFromJson.info.topic, parseServerMessageFromJson.info.workOrderId);
                    } else if (parseServerMessageFromJson.info.type == 0 || JCCoreHttpInterface.isNull(parseServerMessageFromJson.info.userId)) {
                        topic = getTopic(parseServerMessageFromJson.info.topic);
                    } else {
                        topic = getTopicChat(parseServerMessageFromJson.info.topic, parseServerMessageFromJson.info.type, parseServerMessageFromJson.info.userId);
                    }
                    if (topic != null) {
                        topic.routeInfo(parseServerMessageFromJson.info);
                    }
                    EventListener eventListener7 = this.mListener;
                    if (eventListener7 != null) {
                        eventListener7.onInfoMessage(parseServerMessageFromJson.info);
                    }
                }
            }
        }
    }

    private void resolveWithPacket(String str, ServerMessage serverMessage) throws Exception {
        PromisedReply<ServerMessage> remove;
        if (str != null && (remove = this.mFutures.remove(str)) != null && !remove.isDone()) {
            remove.resolve(serverMessage);
        }
    }

    public String getApiKey() {
        return this.mApiKey;
    }

    public String getServerHost() {
        return this.mServerHost;
    }

    public String getMyId() {
        return this.mMyUid;
    }

    public boolean isMe(String str) {
        String str2 = this.mMyUid;
        return str2 != null && str2.equals(str);
    }

    public String getAuthToken() {
        return this.mAuthToken;
    }

    public Date getAuthTokenExpiration() {
        return this.mAuthTokenExpires;
    }

    public boolean isAuthenticated() {
        return this.mConnAuth;
    }

    public String getServerVersion() {
        return this.mServerVersion;
    }

    public String getServerBuild() {
        return this.mServerBuild;
    }

    public boolean isConnected() {
        Connection connection = this.mConnection;
        return connection != null && connection.isConnected();
    }

    public boolean hasConnected() {
        return this.mConnection != null;
    }

    public void setDefaultTypeOfMetaPacket(JavaType javaType, JavaType javaType2) {
        this.mDefaultTypeOfMetaPacket = sTypeFactory.constructParametricType(MsgServerMeta.class, javaType, javaType2, javaType, javaType2);
    }

    public void setDefaultTypeOfMetaPacket(Class<?> cls, Class<?> cls2) {
        setDefaultTypeOfMetaPacket(sTypeFactory.constructType(cls), sTypeFactory.constructType(cls2));
    }

    private JavaType getDefaultTypeOfMetaPacket() {
        return this.mDefaultTypeOfMetaPacket;
    }

    public void setTypeOfMetaPacket(String str, JavaType javaType, JavaType javaType2, JavaType javaType3, JavaType javaType4) {
        this.mTypeOfMetaPacket.put(Topic.getTopicTypeByName(str), sTypeFactory.constructParametricType(MsgServerMeta.class, javaType, javaType2, javaType3, javaType4));
    }

    public void setMeTypeOfMetaPacket(JavaType javaType) {
        JavaType constructType = sTypeFactory.constructType(PrivateType.class);
        this.mTypeOfMetaPacket.put(Topic.TopicType.ME, sTypeFactory.constructParametricType(MsgServerMeta.class, javaType, constructType, javaType, constructType));
    }

    public void setMeTypeOfMetaPacket(Class<?> cls) {
        setMeTypeOfMetaPacket(sTypeFactory.constructType(cls));
    }

    public void setFndTypeOfMetaPacket(JavaType javaType) {
        HashMap<Topic.TopicType, JavaType> hashMap = this.mTypeOfMetaPacket;
        Topic.TopicType topicType = Topic.TopicType.FND;
        TypeFactory typeFactory = sTypeFactory;
        hashMap.put(topicType, typeFactory.constructParametricType(MsgServerMeta.class, typeFactory.constructType(String.class), sTypeFactory.constructType(String.class), javaType, sTypeFactory.constructType(String[].class)));
    }

    public void setFndTypeOfMetaPacket(Class<?> cls) {
        setFndTypeOfMetaPacket(sTypeFactory.constructType(cls));
    }

    protected JavaType getTypeOfMetaPacket(String str) {
        JavaType javaType = this.mTypeOfMetaPacket.get(Topic.getTopicTypeByName(str));
        return javaType != null ? javaType : getDefaultTypeOfMetaPacket();
    }

    protected JavaType resolveMimeType(String str) {
        MimeTypeResolver mimeTypeResolver = this.mMimeResolver;
        JavaType resolve = mimeTypeResolver != null ? mimeTypeResolver.resolve(str) : null;
        if (resolve != null) {
            return resolve;
        }
        if (str == null) {
            return sTypeFactory.constructType(String.class);
        }
        return sTypeFactory.constructType(Byte[].class);
    }

    protected String makeUserAgent() {
        return this.mAppName + " (Android " + this.mOsVersion + "; " + Locale.getDefault().toString() + "); " + LIBRARY;
    }

    public LargeFileHelper getFileUploader() {
        URL url;
        try {
            url = new URL(getBaseUrl(), "./file/u/");
        } catch (MalformedURLException unused) {
            url = null;
        }
        return new LargeFileHelper(url, getApiKey(), getAuthToken(), makeUserAgent());
    }

    public void setDeviceToken(String str) {
        if (str != null) {
            String str2 = this.mDeviceToken;
            if (str2 == null || !str2.equals(str)) {
                this.mDeviceToken = str;
                if (isConnected() && isAuthenticated()) {
                    try {
                        send(getJsonMapper().writeValueAsString(new ClientMessage(new MsgClientHi(null, null, null, this.mDeviceToken, null))));
                    } catch (JsonProcessingException unused) {
                    }
                }
            }
        }
    }

    public void setLanguage(String str) {
        this.mLanguage = str;
    }

    public PromisedReply<ServerMessage> hello() {
        ClientMessage clientMessage = new ClientMessage(new MsgClientHi(getNextId(), VERSION, makeUserAgent(), this.mDeviceToken, this.mLanguage));
        try {
            PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
            this.mFutures.put(clientMessage.f3956hi.f3976id, promisedReply);
            PromisedReply<ServerMessage> thenApply = promisedReply.thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.2
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                    if (serverMessage.ctrl == null) {
                        throw new InvalidObjectException("Unexpected type of reply packet to hello");
                    } else if (serverMessage.ctrl.params == null) {
                        return null;
                    } else {
                        Tinode.this.mServerVersion = (String) serverMessage.ctrl.params.get("ver");
                        Tinode.this.mServerBuild = (String) serverMessage.ctrl.params.get(AbstractC4856e.f14518a);
                        return null;
                    }
                }
            }, null);
            send(getJsonMapper().writeValueAsString(clientMessage));
            return thenApply;
        } catch (JsonProcessingException unused) {
            return null;
        }
    }

    protected <Pu, Pr> PromisedReply<ServerMessage> account(String str, String str2, String str3, boolean z, String[] strArr, MetaSetDesc<Pu, Pr> metaSetDesc, Credential[] credentialArr) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientAcc(getNextId(), str, str2, str3, z, metaSetDesc));
        if (strArr != null) {
            try {
                for (String str4 : strArr) {
                    clientMessage.acc.addTag(str4);
                }
            } catch (JsonProcessingException unused) {
                return null;
            }
        }
        if (credentialArr != null) {
            for (Credential credential : credentialArr) {
                clientMessage.acc.addCred(credential);
            }
        }
        send(getJsonMapper().writeValueAsString(clientMessage));
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.acc.f3973id, promisedReply);
        return z ? promisedReply.thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.3
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                try {
                    Tinode.this.loginSuccessful(serverMessage.ctrl);
                    return null;
                } catch (Exception e) {
                    Log.i("Tinode", "Exception while parsing server response", e);
                    return null;
                }
            }
        }, null) : promisedReply;
    }

    public <Pu, Pr> PromisedReply<ServerMessage> createAccountBasic(String str, String str2, boolean z, MetaSetDesc<Pu, Pr> metaSetDesc) {
        return account("new", AuthScheme.LOGIN_BASIC, AuthScheme.encodeBasicToken(str, str2), z, null, metaSetDesc, null);
    }

    public <Pu, Pr> PromisedReply<ServerMessage> createAccountBasic(String str, String str2, boolean z, String[] strArr, MetaSetDesc<Pu, Pr> metaSetDesc) {
        return account("new", AuthScheme.LOGIN_BASIC, AuthScheme.encodeBasicToken(str, str2), z, strArr, metaSetDesc, null);
    }

    public <Pu, Pr> PromisedReply<ServerMessage> createAccountBasic(String str, String str2, boolean z, String[] strArr, MetaSetDesc<Pu, Pr> metaSetDesc, Credential[] credentialArr) {
        return account("new", AuthScheme.LOGIN_BASIC, AuthScheme.encodeBasicToken(str, str2), z, strArr, metaSetDesc, credentialArr);
    }

    protected PromisedReply<ServerMessage> updateAccountSecret(String str, String str2, String str3) {
        return account(str, str2, str3, false, null, null, null);
    }

    public PromisedReply<ServerMessage> updateAccountBasic(String str, String str2, String str3) {
        return updateAccountSecret(str, AuthScheme.LOGIN_BASIC, AuthScheme.encodeBasicToken(str2, str3));
    }

    public PromisedReply<ServerMessage> loginBasic(String str, String str2) throws Exception {
        return login(AuthScheme.LOGIN_BASIC, AuthScheme.encodeBasicToken(str, str2), null);
    }

    public PromisedReply<ServerMessage> loginToken(String str, Credential[] credentialArr) throws Exception {
        return login("token", str, credentialArr);
    }

    public PromisedReply<ServerMessage> loginToken(String str) throws Exception {
        return loginToken(str, null);
    }

    public PromisedReply<ServerMessage> requestResetSecret(String str, String str2, String str3) throws Exception {
        return login(AuthScheme.LOGIN_RESET, AuthScheme.encodeResetSecret(str, str2, str3), null);
    }

    protected PromisedReply<ServerMessage> login(String str) throws Exception {
        AuthScheme parse = AuthScheme.parse(str);
        if (parse != null) {
            return login(parse.scheme, parse.secret, null);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginSuccessful(MsgServerCtrl msgServerCtrl) throws InvalidObjectException, ParseException {
        if (msgServerCtrl != null) {
            String stringParam = msgServerCtrl.getStringParam("user");
            String str = this.mMyUid;
            if (str == null || str.equals(stringParam)) {
                this.mMyUid = stringParam;
                Storage storage = this.mStore;
                if (storage != null) {
                    storage.setMyUid(this.mMyUid);
                }
                loadTopics();
                loadUserAll();
                this.mAuthToken = msgServerCtrl.getStringParam("token");
                this.mAuthTokenExpires = sDateFormat.parse(msgServerCtrl.getStringParam("expires"));
                if (msgServerCtrl.code < 300) {
                    this.mConnAuth = true;
                    EventListener eventListener = this.mListener;
                    if (eventListener != null) {
                        eventListener.onLogin(msgServerCtrl.code, msgServerCtrl.text);
                        return;
                    }
                    return;
                }
                return;
            }
            logout();
            EventListener eventListener2 = this.mListener;
            if (eventListener2 != null) {
                eventListener2.onLogin(400, "UID mismatch");
                return;
            }
            return;
        }
        throw new InvalidObjectException("Unexpected type of reply packet");
    }

    protected PromisedReply<ServerMessage> login(String str, String str2, Credential[] credentialArr) throws Exception {
        if (this.mAutologin) {
            this.mLoginCredentials = new LoginCredentials(str, str2);
        }
        if (isAuthenticated()) {
            return new PromisedReply<>((ServerMessage) null);
        }
        ClientMessage clientMessage = new ClientMessage(new MsgClientLogin(getNextId(), str, str2));
        if (credentialArr != null) {
            for (Credential credential : credentialArr) {
                clientMessage.login.addCred(credential);
            }
        }
        send(getJsonMapper().writeValueAsString(clientMessage));
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.login.f3979id, promisedReply);
        return promisedReply.thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.4
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) throws Exception {
                Tinode.this.loginSuccessful(serverMessage.ctrl);
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tinodesdk.Tinode.5
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public PromisedReply<ServerMessage> onFailure(Exception exc) {
                if (exc instanceof ServerResponseException) {
                    ServerResponseException serverResponseException = (ServerResponseException) exc;
                    int code = serverResponseException.getCode();
                    if (code >= 400 && code < 500) {
                        Tinode.this.mLoginCredentials = null;
                        Tinode.this.mAuthToken = null;
                        Tinode.this.mAuthTokenExpires = null;
                    }
                    Tinode.this.mConnAuth = false;
                    if (Tinode.this.mListener != null) {
                        Tinode.this.mListener.onLogin(serverResponseException.getCode(), serverResponseException.getMessage());
                    }
                }
                return new PromisedReply<>(exc);
            }
        });
    }

    public void setAutologin(boolean z) {
        this.mAutologin = z;
    }

    public void disconnect() {
        setAutologin(false);
        Connection connection = this.mConnection;
        if (connection != null) {
            connection.disconnect();
        }
    }

    public void logout() {
        disconnect();
        this.mMyUid = null;
        Storage storage = this.mStore;
        if (storage != null) {
            storage.logout();
        }
    }

    public <Pu, Pr, T> PromisedReply<ServerMessage> subscribe(String str, String str2, String str3, MsgSetMeta<Pu, Pr> msgSetMeta, MsgGetMeta msgGetMeta) {
        MsgClientSub msgClientSub = new MsgClientSub(getNextId(), str, msgSetMeta, msgGetMeta);
        if (str2 != null) {
            msgClientSub.orderId = str2;
        }
        if (str3 != null) {
            msgClientSub.workOrderId = str3;
        }
        if (msgClientSub.topic != null && msgClientSub.topic.equals(TOPIC_ME)) {
            msgClientSub.limit = Integer.valueOf(JCCoreInterface.getOrderViewMax());
            msgClientSub.orderId = null;
            msgClientSub.workOrderId = null;
            msgClientSub.viewday = Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getViewDay());
        }
        ClientMessage clientMessage = new ClientMessage(msgClientSub);
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.sub.f3982id, promisedReply);
        return promisedReply;
    }

    public <Pu, Pr, T> PromisedReply<ServerMessage> subscribe(Topic topic, MsgSetMeta<Pu, Pr> msgSetMeta, MsgGetMeta msgGetMeta) {
        MsgClientSub msgClientSub = new MsgClientSub(getNextId(), topic.getName(), msgSetMeta, msgGetMeta);
        if (topic.isMallType()) {
            msgClientSub.orderId = topic.getOrderId();
        }
        if (topic.isCustomerType()) {
            msgClientSub.workOrderId = topic.getWorkOrderId();
        }
        if (topic.isAgenType()) {
            msgClientSub.fastId = "new";
        }
        if (msgClientSub.topic != null && msgClientSub.topic.equals(TOPIC_ME)) {
            msgClientSub.limit = Integer.valueOf(JCCoreInterface.getOrderViewMax());
            msgClientSub.orderId = null;
            msgClientSub.workOrderId = null;
            msgClientSub.viewday = Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getViewDay());
        }
        ClientMessage clientMessage = new ClientMessage(msgClientSub);
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.sub.f3982id, promisedReply);
        return promisedReply;
    }

    public PromisedReply<ServerMessage> leave(String str, boolean z, String str2, String str3) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientLeave(getNextId(), str, z, str2, str3));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.leave.f3978id, promisedReply);
        return promisedReply;
    }

    public PromisedReply<ServerMessage> publish(String str, Object obj) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientPub(getNextId(), str, true, obj, true));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.pub.f3980id, promisedReply);
        return promisedReply;
    }

    public PromisedReply<ServerMessage> getMeta(String str, MsgGetMeta msgGetMeta) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientGet(getNextId(), str, msgGetMeta));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.get.f3975id, promisedReply);
        return promisedReply;
    }

    public <Pu, Pr, T> PromisedReply<ServerMessage> setMeta(String str, MsgSetMeta<Pu, Pr> msgSetMeta) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientSet(getNextId(), str, msgSetMeta));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.set.f3981id, promisedReply);
        return promisedReply;
    }

    private PromisedReply<ServerMessage> sendDeleteMessage(ClientMessage clientMessage) {
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.del.f3974id, promisedReply);
        return promisedReply;
    }

    public PromisedReply<ServerMessage> delMessage(String str, int i, int i2, boolean z) {
        return sendDeleteMessage(new ClientMessage(new MsgClientDel(getNextId(), str, i, i2, z)));
    }

    public PromisedReply<ServerMessage> delMessage(String str, List<Integer> list, boolean z) {
        return sendDeleteMessage(new ClientMessage(new MsgClientDel(getNextId(), str, list, z)));
    }

    public PromisedReply<ServerMessage> delMessage(String str, int i, boolean z) {
        return sendDeleteMessage(new ClientMessage(new MsgClientDel(getNextId(), str, i, z)));
    }

    public PromisedReply<ServerMessage> delTopic(String str) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientDel(getNextId(), str));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.del.f3974id, promisedReply);
        return promisedReply;
    }

    public PromisedReply<ServerMessage> delSubscription(String str, String str2) {
        ClientMessage clientMessage = new ClientMessage(new MsgClientDel(getNextId(), str, str2));
        try {
            send(getJsonMapper().writeValueAsString(clientMessage));
        } catch (JsonProcessingException unused) {
        }
        PromisedReply<ServerMessage> promisedReply = new PromisedReply<>();
        this.mFutures.put(clientMessage.del.f3974id, promisedReply);
        return promisedReply;
    }

    protected void note(String str, String str2, String str3, String str4, int i) {
        try {
            send(getJsonMapper().writeValueAsString(new ClientMessage(new MsgClientNote(str, str2, str3, str4, i))));
        } catch (JsonProcessingException unused) {
        }
    }

    public void noteKeyPress(String str, String str2, String str3) {
        note(str, str2, str3, NOTE_KP, 0);
    }

    public void noteRead(String str, String str2, String str3, int i) {
        note(str, str2, str3, "read", i);
    }

    public void noteRecv(String str, String str2, String str3, int i) {
        note(str, str2, str3, "recv", i);
    }

    protected void send(String str) {
        Connection connection = this.mConnection;
        if (connection == null || !connection.isConnected()) {
            throw new NotConnectedException("No connection");
        }
        Log.d("Tinode", "out: " + str);
        this.mConnection.send(str);
    }

    public static Topic newTopic(Tinode tinode, String str, Topic.JcTopicListener jcTopicListener) {
        if (TOPIC_ME.equals(str)) {
            return new MeTopic(tinode, jcTopicListener);
        }
        if (TOPIC_FND.equals(str)) {
            return new FndTopic(tinode, jcTopicListener);
        }
        return new ComTopic(tinode, str, jcTopicListener);
    }

    public static Topic newTopic(Tinode tinode, String str, String str2, int i, String str3, Topic.JcTopicListener jcTopicListener) {
        if (TOPIC_ME.equals(str)) {
            return new MeTopic(tinode, jcTopicListener);
        }
        if (TOPIC_FND.equals(str)) {
            return new FndTopic(tinode, jcTopicListener);
        }
        return new ComTopic(tinode, str, str2, i, str3, jcTopicListener);
    }

    public static Topic newTopic(Tinode tinode, String str, String str2, Topic.JcTopicListener jcTopicListener) {
        if (TOPIC_ME.equals(str)) {
            return new MeTopic(tinode, jcTopicListener);
        }
        if (TOPIC_FND.equals(str)) {
            return new FndTopic(tinode, jcTopicListener);
        }
        return new ComTopic(tinode, str, str2, jcTopicListener);
    }

    public static Topic newTopicTmp(TopicData topicData, Topic.JcTopicListener jcTopicListener) {
        Tinode tinode = Cache.getTinode();
        if (TOPIC_ME.equals(topicData.topicName)) {
            return new MeTopic(tinode, jcTopicListener);
        }
        if (TOPIC_FND.equals(topicData.topicName)) {
            return new FndTopic(tinode, jcTopicListener);
        }
        ComTopic comTopic = new ComTopic(tinode, topicData.topicName, jcTopicListener);
        if (topicData.topicType == TopicData.EnumC2011TT.MALL) {
            comTopic.setOrderId(topicData.orderId);
        } else if (topicData.topicType == TopicData.EnumC2011TT.AGENTCHAT) {
            comTopic.setUserType(topicData.userType);
            comTopic.setUserId(topicData.userId);
        } else if (topicData.topicType == TopicData.EnumC2011TT.CUSTOMER) {
            comTopic.setWorkOrderId(topicData.workOrderId);
        } else if (topicData.topicType == TopicData.EnumC2011TT.CHAT) {
            comTopic.setUserType(topicData.userType);
            comTopic.setUserId(topicData.userId);
        } else if (!(topicData.topicType == TopicData.EnumC2011TT.CHATWORLD || topicData.topicType == TopicData.EnumC2011TT.CHATSYSTEM || topicData.topicType == TopicData.EnumC2011TT.CHATGROUP)) {
            TopicData.EnumC2011TT tt = topicData.topicType;
            TopicData.EnumC2011TT tt2 = TopicData.EnumC2011TT.UNKNOW;
        }
        return comTopic;
    }

    public Topic newTopic(String str, Topic.JcTopicListener jcTopicListener) {
        return newTopic(this, str, jcTopicListener);
    }

    public Topic newTopic(Subscription subscription) {
        if (TOPIC_ME.equals(subscription.topic)) {
            return new MeTopic(this, (Topic.JcTopicListener) null);
        }
        if (TOPIC_FND.equals(subscription.topic)) {
            return new FndTopic(this, null);
        }
        return new ComTopic(this, subscription);
    }

    protected Topic maybeCreateTopic(MsgServerMeta msgServerMeta, TopicData topicData) {
        Topic topic;
        ComTopic comTopic;
        if (topicData.topicType == TopicData.EnumC2011TT.ME) {
            topic = new MeTopic(this, msgServerMeta.desc);
        } else {
            if (topicData.topicType == TopicData.EnumC2011TT.MALL) {
                comTopic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
                comTopic.setOrderId(topicData.orderId);
            } else if (topicData.topicType == TopicData.EnumC2011TT.AGENTCHAT) {
                comTopic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
                comTopic.setUserId(topicData.userId);
                comTopic.setUserType(topicData.userType);
            } else if (topicData.topicType == TopicData.EnumC2011TT.CUSTOMER) {
                comTopic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
                comTopic.setWorkOrderId(topicData.workOrderId);
            } else if (topicData.topicType == TopicData.EnumC2011TT.CHATWORLD) {
                topic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
            } else if (topicData.topicType == TopicData.EnumC2011TT.CHATSYSTEM) {
                comTopic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
                comTopic.setUserId(topicData.userId);
                comTopic.setUserType(topicData.userType);
            } else if (topicData.topicType == TopicData.EnumC2011TT.CHAT) {
                comTopic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
                comTopic.setUserId(topicData.userId);
                comTopic.setUserType(topicData.userType);
            } else if (topicData.topicType == TopicData.EnumC2011TT.CHATGROUP) {
                topic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
            } else if (topicData.topicType == TopicData.EnumC2011TT.UNKNOW) {
                topic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
            } else {
                topic = new ComTopic(this, msgServerMeta.topic, msgServerMeta.desc);
            }
            topic = comTopic;
        }
        registerTopic(topic);
        return topic;
    }

    public MeTopic getMeTopic() {
        return (MeTopic) getTopic(TOPIC_ME);
    }

    public FndTopic getFndTopic() {
        return (FndTopic) getTopic(TOPIC_FND);
    }

    public List<Topic> getTopics() {
        ArrayList arrayList = new ArrayList(this.mTopics.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends Topic> List<T> getFilteredTopics(TopicFilter topicFilter) {
        if (topicFilter == 0) {
            return (List<T>) getTopics();
        }
        ArrayList arrayList = new ArrayList();
        for (Topic topic : this.mTopics.values()) {
            if (topicFilter.isIncluded(topic)) {
                arrayList.add(topic);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public Topic getTopic(String str) {
        return getTopic(str, true);
    }

    public Topic getJcAgentTopic(String str) {
        Topic topic;
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null || (topic = hashMap.get(str)) == null || topic.getUserType() != 1) {
            return null;
        }
        return topic;
    }

    public Topic getTopic(String str, boolean z) {
        if (str == null) {
            return null;
        }
        String unionKkeyNormal = getUnionKkeyNormal(str);
        if (z && !this.mTopics.containsKey(unionKkeyNormal)) {
            registerTopic(newTopic(this, str, null));
        }
        return this.mTopics.get(str);
    }

    public Topic getTopicOrder(String str, String str2) {
        return getTopicOrder(str, str2, true);
    }

    public Topic getTopicWork(String str, String str2) {
        return getTopicWork(str, str2, true);
    }

    public Topic getTopicWork(String str, String str2, boolean z) {
        Topic topic;
        if (TOPIC_ME.equals("" + str)) {
            return getTopic(str);
        }
        Topic topic2 = null;
        if (str == null || str2 == null) {
            return null;
        }
        String unionKkeyWork = getUnionKkeyWork(str, str2);
        if (z && !this.mTopics.containsKey(unionKkeyWork)) {
            Topic newTopic = newTopic(this, str, str2, null);
            newTopic.setOnline(isTopicOnline(newTopic.getName()));
            registerTopic(newTopic);
            for (Topic topic3 : getTopicListFk(str2)) {
                if (topic2 == null || topic3.getSeq() > topic2.getSeq()) {
                    topic2 = topic3;
                }
            }
            if (topic2 != null) {
                newTopic.setSeq(topic2.getSeq());
                newTopic.setRecv(topic2.getRecv());
                newTopic.setRead(topic2.getRead());
                newTopic.setTouched(topic2.getTouched());
                Subscription subscription = new Subscription();
                subscription.seq = topic2.getSeq();
                subscription.recv = topic2.getRecv();
                subscription.read = topic2.getRead();
                subscription.touched = topic2.getTouched();
                newTopic.setPub(topic2.getPub());
                newTopic.setmDesc(topic2.getmDesc());
                newTopic.setUpdated(topic2.getUpdated());
                newTopic.setCreated(topic2.getCreated());
                newTopic.setClear(topic2.getClear());
                newTopic.setmSubs(topic2.getmSubs());
                newTopic.setPriv(topic2.getPriv());
                StoredTopic storedTopic = (StoredTopic) topic2.getLocal();
                if (storedTopic != null) {
                    StoredTopic storedTopic2 = (StoredTopic) newTopic.getLocal();
                    storedTopic2.lastUsed = storedTopic.lastUsed;
                    storedTopic2.maxLocalSeq = storedTopic.maxLocalSeq;
                    storedTopic2.minLocalSeq = storedTopic.minLocalSeq;
                    storedTopic2.nextUnsentId = storedTopic.nextUnsentId;
                    storedTopic2.status = storedTopic.status;
                }
                newTopic.update(subscription);
            } else {
                Storage storage = this.mStore;
                if (storage != null && storage.isReady()) {
                    StoredTopic storedTopic3 = (StoredTopic) newTopic.getLocal();
                    if (storedTopic3 != null) {
                        topic = this.mStore.readOneWorkOrderBig(this, storedTopic3.f3953id, str2);
                    } else {
                        topic = this.mStore.readOneWorkOrderBig(this, str2);
                    }
                    if (topic != null) {
                        newTopic.setSeq(topic.getSeq());
                        newTopic.setRecv(topic.getRecv());
                        newTopic.setRead(topic.getRead());
                        newTopic.setTouched(topic.getTouched());
                        Subscription subscription2 = new Subscription();
                        subscription2.seq = topic.getSeq();
                        subscription2.recv = topic.getRecv();
                        subscription2.read = topic.getRead();
                        subscription2.touched = topic.getTouched();
                        newTopic.setPub(topic.getPub());
                        newTopic.setmDesc(topic.getmDesc());
                        newTopic.setUpdated(topic.getUpdated());
                        newTopic.setCreated(topic.getCreated());
                        newTopic.setClear(topic.getClear());
                        newTopic.setmSubs(topic.getmSubs());
                        newTopic.setPriv(topic.getPriv());
                        StoredTopic storedTopic4 = (StoredTopic) topic.getLocal();
                        if (storedTopic4 != null) {
                            StoredTopic storedTopic5 = (StoredTopic) newTopic.getLocal();
                            storedTopic5.lastUsed = storedTopic4.lastUsed;
                            storedTopic5.maxLocalSeq = storedTopic4.maxLocalSeq;
                            storedTopic5.minLocalSeq = storedTopic4.minLocalSeq;
                            storedTopic5.nextUnsentId = storedTopic4.nextUnsentId;
                            storedTopic5.status = storedTopic4.status;
                        }
                        newTopic.update(subscription2);
                    }
                }
            }
        }
        return this.mTopics.get(unionKkeyWork);
    }

    public void maybeUpdateCustomerStoredTopic(Topic topic) {
        StoredTopic storedTopic;
        Storage storage = this.mStore;
        if (storage != null && storage.isReady()) {
            StoredTopic storedTopic2 = (StoredTopic) topic.getLocal();
            long j = -1;
            if (storedTopic2 != null) {
                j = storedTopic2.f3953id;
            }
            Topic readOneWorkOrderBig = this.mStore.readOneWorkOrderBig(this, j, topic.getWorkOrderId());
            if (readOneWorkOrderBig != null && (storedTopic = (StoredTopic) readOneWorkOrderBig.getLocal()) != null) {
                StoredTopic storedTopic3 = (StoredTopic) topic.getLocal();
                storedTopic3.lastUsed = storedTopic.lastUsed;
                storedTopic3.maxLocalSeq = storedTopic.maxLocalSeq;
                storedTopic3.minLocalSeq = storedTopic.minLocalSeq;
                storedTopic3.nextUnsentId = storedTopic.nextUnsentId;
                storedTopic3.status = storedTopic.status;
            }
        }
    }

    public Topic getTopicOrder(String str, String str2, boolean z) {
        if (TOPIC_ME.equals("" + str)) {
            return getTopic(str);
        }
        if (str == null || str2 == null) {
            return null;
        }
        String unionKkeyOrder = getUnionKkeyOrder(str, str2);
        if (z && !this.mTopics.containsKey(unionKkeyOrder)) {
            registerTopic(newTopic(this, str, str2, 0, null, null));
        }
        return this.mTopics.get(unionKkeyOrder);
    }

    public Topic getTopicChat(String str, int i, String str2) {
        return getTopicChat(str, i, str2, true);
    }

    public List<Topic> getTopicMyAgent(String str, int i, String str2) {
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str3 : hashMap.keySet()) {
            if (str3.contains("#FK")) {
                arrayList.add(this.mTopics.get(str3));
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicMyAgent() {
        StoredMessage loadNewlyMessage;
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str : hashMap.keySet()) {
            Topic topic = this.mTopics.get(str);
            if (topic.isAgenType() && topic.getNewlyMessage() != null) {
                if (topic.getMsgTime() == null && (loadNewlyMessage = MessageDb.loadNewlyMessage(topic)) != null) {
                    topic.setMsgTime(loadNewlyMessage.f3987ts);
                }
                arrayList.add(topic);
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicListByName(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.mTopics == null) {
            return arrayList;
        }
        String unionKkeyNormal = getUnionKkeyNormal(str);
        String unionKkeyOrderPre = getUnionKkeyOrderPre(str);
        String unionKkeyWorkPre = getUnionKkeyWorkPre(str);
        for (String str2 : this.mTopics.keySet()) {
            if (str2.equals(unionKkeyNormal) || str2.startsWith(unionKkeyOrderPre) || str2.startsWith(unionKkeyWorkPre)) {
                arrayList.add(this.mTopics.get(str2));
            }
        }
        return arrayList;
    }

    public Topic getTopic(TopicData topicData) {
        Topic topic = null;
        if (topicData.topicType == TopicData.EnumC2011TT.ME) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                return this.mTopics.get(topicData.topicName);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.MALL) {
            String unionKkeyOrder = getUnionKkeyOrder(topicData.topicName, topicData.orderId);
            if (this.mTopics.containsKey(unionKkeyOrder)) {
                return this.mTopics.get(unionKkeyOrder);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.AGENTCHAT) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                return this.mTopics.get(topicData.topicName);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.CUSTOMER) {
            String unionKkeyWork = getUnionKkeyWork(topicData.topicName, topicData.workOrderId);
            if (this.mTopics.containsKey(unionKkeyWork)) {
                return this.mTopics.get(unionKkeyWork);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.CHAT) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                topic = this.mTopics.get(topicData.topicName);
            }
            if (topic != null && topic.getUserType() == 0) {
                topic.setUserType(topicData.userType);
                topic.setUserId("" + topicData.userId);
                Storage storage = this.mStore;
                if (storage != null) {
                    storage.topicUpdate(topic);
                }
            }
            return topic;
        } else if (topicData.topicType == TopicData.EnumC2011TT.CHATSYSTEM) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                return this.mTopics.get(topicData.topicName);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.CHATWORLD) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                return this.mTopics.get(topicData.topicName);
            }
            return null;
        } else if (topicData.topicType == TopicData.EnumC2011TT.CHATGROUP) {
            if (this.mTopics.containsKey(topicData.topicName)) {
                return this.mTopics.get(topicData.topicName);
            }
            return null;
        } else if (topicData.topicType != TopicData.EnumC2011TT.UNKNOW || !this.mTopics.containsKey(topicData.topicName)) {
            return null;
        } else {
            return this.mTopics.get(topicData.topicName);
        }
    }

    public List<Topic> getTopicListByWorkId(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.mTopics == null) {
            return arrayList;
        }
        String unionKkeyWorkTail = getUnionKkeyWorkTail(str);
        for (String str2 : this.mTopics.keySet()) {
            if (str2.endsWith(unionKkeyWorkTail)) {
                arrayList.add(this.mTopics.get(str2));
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicListFK() {
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (hashMap == null) {
            return arrayList;
        }
        for (String str : hashMap.keySet()) {
            if (str.contains("#FK")) {
                arrayList.add(this.mTopics.get(str));
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicListFk(String str) {
        Topic topic;
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (!(hashMap == null || str == null)) {
            for (String str2 : hashMap.keySet()) {
                if (str2.endsWith(str) && (topic = this.mTopics.get(str2)) != null) {
                    arrayList.add(topic);
                }
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicListGDRun(String str) {
        Topic topic;
        ArrayList arrayList = new ArrayList();
        HashMap<String, Topic> hashMap = this.mTopics;
        if (!(hashMap == null || str == null)) {
            for (String str2 : hashMap.keySet()) {
                if (str2.endsWith(str) && (topic = this.mTopics.get(str2)) != null) {
                    arrayList.add(topic);
                }
            }
        }
        return arrayList;
    }

    public List<Topic> getTopicListByWorkId(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (this.mTopics == null) {
            return arrayList;
        }
        String unionKkeyWorkTail = getUnionKkeyWorkTail(str2);
        String unionKkeyWorkPre = getUnionKkeyWorkPre(str);
        for (String str3 : this.mTopics.keySet()) {
            if (str3.endsWith(unionKkeyWorkTail) && !str3.startsWith(unionKkeyWorkPre)) {
                arrayList.add(this.mTopics.get(str3));
            }
        }
        return arrayList;
    }

    public Topic getTopicChat(String str, int i, String str2, boolean z) {
        Topic topic;
        if (TOPIC_ME.equals("" + str)) {
            return getTopic(str);
        }
        if (str == null || JCCoreHttpInterface.isNull(str2)) {
            return null;
        }
        if (!z || this.mTopics.containsKey(str)) {
            topic = this.mTopics.get(str);
        } else {
            topic = newTopic(this, str, null, i, str2, null);
            registerTopic(topic);
        }
        if (topic != null && topic.getUserType() == 0 && JCCoreHttpInterface.isNull(topic.getUserId())) {
            topic.setUserType(i);
            topic.setUserId(str2);
            Storage storage = this.mStore;
            if (storage != null) {
                storage.topicUpdate(topic);
            }
        }
        return topic;
    }

    public void registerTopic(Topic topic) {
        if (this.mStore != null) {
            if (!topic.isPersisted()) {
                this.mStore.topicAdd(topic);
            }
            topic.setStorage(this.mStore);
        }
        if (!JCCoreHttpInterface.isNull(topic.getOrderId())) {
            this.mTopics.put(getUnionKkeyOrder(topic.getName(), topic.getOrderId()), topic);
        } else if (!JCCoreHttpInterface.isNull(topic.getWorkOrderId())) {
            this.mTopics.put(getUnionKkeyWork(topic.getName(), topic.getWorkOrderId()), topic);
        } else {
            this.mTopics.put(topic.getName(), topic);
        }
    }

    public void registerUser(User user) {
        if (user != null && user.uid != null) {
            if (this.mUsers == null) {
                this.mUsers = new HashMap<>();
            }
            this.mUsers.put(user.uid, user);
        }
    }

    public void unregisterTopic(Topic topic) {
        Topic topic2;
        if (topic.isMallType()) {
            topic2 = this.mTopics.remove(getUnionKkeyOrder(topic.getName(), topic.getOrderId()));
        } else if (topic.isCustomerType()) {
            topic2 = this.mTopics.remove(getUnionKkeyWork(topic.getName(), topic.getWorkOrderId()));
        } else {
            topic2 = this.mTopics.remove(topic.getName());
        }
        Log.e("需要移除topic", "" + topic + ConstantUtils.PLACEHOLDER_STR_TWO + topic2);
        if (topic2 != null && this.mStore != null) {
            topic2.setStorage(null);
            boolean z = this.mStore.topicDelete(topic);
            Log.e("需要移除topic", "" + topic + ConstantUtils.PLACEHOLDER_STR_TWO + z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void unregisterTopic(String str) {
        Topic remove = this.mTopics.remove(str);
        if (remove != null && this.mStore != null) {
            remove.setStorage(null);
            this.mStore.topicDelete(remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean changeTopicName(Topic topic, String str) {
        boolean z;
        z = this.mTopics.remove(str) != null;
        this.mTopics.put(topic.getName(), topic);
        if (this.mStore != null) {
            this.mStore.topicUpdate(topic);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public User getUser(String str) {
        Storage storage;
        User user = this.mUsers.get(str);
        if (!(user != null || (storage = this.mStore) == null || (user = storage.userGet(str)) == null)) {
            this.mUsers.put(str, user);
        }
        return user;
    }

    void loadUserAll() {
        Storage storage = this.mStore;
        if (storage != null && storage.isReady()) {
            for (User user : this.mStore.userGetAll()) {
                this.mUsers.put(user.uid, user);
            }
        }
    }

    public String getUserNickname(String str) {
        User user;
        if (isMe(str)) {
            return JCCoreInterface.getInstance().getJcCoreUserData().getNickname();
        }
        HashMap<String, User> hashMap = this.mUsers;
        if (hashMap == null || (user = hashMap.get(str)) == null || !(user.pub instanceof VxCard)) {
            return "";
        }
        VxCard vxCard = (VxCard) user.pub;
        return JCCoreHttpInterface.isNull(vxCard.f3996fn) ? JCCoreHttpInterface.isNull(vxCard.name) ? "" : vxCard.name : vxCard.f3996fn;
    }

    public String getUserPhoto(String str) {
        User user;
        VxCard vxCard;
        if (isMe(str)) {
            String logo = JCCoreInterface.getInstance().getJcCoreUserData().getLogo();
            return JCCoreHttpInterface.isNull(logo) ? JCCoreInterface.getInstance().getJcCoreUserData().getDefaultLogo() : logo;
        }
        HashMap<String, User> hashMap = this.mUsers;
        if (hashMap == null || (user = hashMap.get(str)) == null || !(user.pub instanceof VxCard) || (vxCard = (VxCard) user.pub) == null || vxCard.photo == null || JCCoreHttpInterface.isNull(vxCard.photo.url)) {
            return JCCoreInterface.getInstance().getJcCoreUserData().getDefaultLogo();
        }
        return vxCard.photo.url;
    }

    void addUser(String str) {
        User user = new User(str);
        this.mUsers.put(str, user);
        Storage storage = this.mStore;
        if (storage != null) {
            storage.userAdd(user);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateUser(Subscription subscription) {
        User user = this.mUsers.get(subscription.user);
        if (user == null) {
            user = new User(subscription);
            this.mUsers.put(subscription.user, user);
            this.mStore.userAdd(user);
        } else {
            user.merge(subscription);
        }
        Storage storage = this.mStore;
        if (storage != null) {
            storage.userUpdate(user);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateUser(String str, Description description) {
        User user = this.mUsers.get(str);
        if (user == null) {
            user = new User(str, description);
            this.mUsers.put(str, user);
            this.mStore.userAdd(user);
        } else {
            user.merge(description);
        }
        Storage storage = this.mStore;
        if (storage != null) {
            storage.userUpdate(user);
        }
    }

    protected ServerMessage parseServerMessageFromJson(String str) {
        ObjectMapper jsonMapper;
        JsonParser createParser;
        ServerMessage serverMessage = new ServerMessage();
        try {
            jsonMapper = getJsonMapper();
            createParser = jsonMapper.getFactory().createParser(str);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (createParser.mo52548n() == JsonToken.START_OBJECT) {
            while (createParser.mo52548n() != JsonToken.END_OBJECT) {
                String E = createParser.mo52585E();
                createParser.mo52548n();
                AbstractC4920e eVar = (AbstractC4920e) jsonMapper.readTree(createParser);
                char c = 65535;
                switch (E.hashCode()) {
                    case 3064427:
                        if (E.equals("ctrl")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3076010:
                        if (E.equals("data")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 3237038:
                        if (E.equals("info")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3347973:
                        if (E.equals(C3819ag.f11223a)) {
                            c = 4;
                            break;
                        }
                        break;
                    case 3449392:
                        if (E.equals("pres")) {
                            c = 1;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    serverMessage.ctrl = (MsgServerCtrl) jsonMapper.readValue(eVar.mo53154j(), MsgServerCtrl.class);
                } else if (c == 1) {
                    serverMessage.pres = (MsgServerPres) jsonMapper.readValue(eVar.mo53154j(), MsgServerPres.class);
                } else if (c == 2) {
                    serverMessage.info = (MsgServerInfo) jsonMapper.readValue(eVar.mo53154j(), MsgServerInfo.class);
                } else if (c == 3) {
                    serverMessage.data = (MsgServerData) jsonMapper.readValue(eVar.mo53154j(), MsgServerData.class);
                } else if (c != 4) {
                    Log.i("Tinode", "Unknown field in packet: '" + E + "'");
                } else if (eVar.mo53009h("topic")) {
                    serverMessage.meta = (MsgServerMeta) jsonMapper.readValue(eVar.mo53154j(), getTypeOfMetaPacket(eVar.mo53022a("topic").mo53037O()));
                } else {
                    Log.i("Tinode", "Failed to parse {meta}: missing topic name");
                }
            }
            createParser.close();
            if (serverMessage.isValid()) {
                return serverMessage;
            }
            return null;
        }
        throw new JsonParseException(createParser, "Packet must start with an object", createParser.mo52549k());
    }

    private synchronized String getNextId() {
        int i;
        i = this.mMsgId + 1;
        this.mMsgId = i;
        return String.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String nextUniqueString() {
        this.mNameCounter++;
        return Long.toString(((new Date().getTime() - 1414213562373L) << 16) + (this.mNameCounter & 65535), 32);
    }

    long getTimeAdjustment() {
        return this.mTimeAdjustment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class LoginCredentials {
        String scheme;
        String secret;

        LoginCredentials(String str, String str2) {
            this.scheme = str;
            this.secret = str2;
        }
    }

    /* loaded from: classes2.dex */
    class HeartBeat extends Timer {
        public static final String TAG = "HeartBeat";
        private ConcurrentHashMap<String, Integer> recvQueue = new ConcurrentHashMap<>();

        public HeartBeat() {
            super(TAG, true);
            schedule(new TimerTask() { // from class: co.tinode.tinodesdk.Tinode.HeartBeat.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    for (String str : HeartBeat.this.recvQueue.keySet()) {
                        Tinode.this.noteRecv(str, "", "", ((Integer) HeartBeat.this.recvQueue.remove(str)).intValue());
                    }
                }
            }, 150L, 300L);
        }

        public void post(String str, int i) {
            this.recvQueue.put(str, Integer.valueOf(i));
        }
    }

    public void attachMeTopic(Topic.JcTopicListener jcTopicListener) {
        try {
            Cache.attachMeTopic(jcTopicListener).thenApply(new PromisedReply.SuccessListener() { // from class: co.tinode.tinodesdk.Tinode.6
                @Override // co.tinode.tinodesdk.PromisedReply.SuccessListener
                public PromisedReply onSuccess(Object obj) {
                    return null;
                }
            }, new PromisedReply.FailureListener() { // from class: co.tinode.tinodesdk.Tinode.7
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply onFailure(Exception exc) {
                    Log.w("Tinode", "Error subscribing to 'me' topic", exc);
                    if (!(exc instanceof ServerResponseException) || ((ServerResponseException) exc).getCode() != 404) {
                        return null;
                    }
                    Cache.getTinode().logout();
                    return null;
                }
            });
        } catch (NotConnectedException e) {
            e.printStackTrace();
        } catch (NotSynchronizedException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            Log.i("Tinode", "Subscription failed", e3);
            e3.printStackTrace();
        }
    }

    public boolean isTopicOnline(String str) {
        Map<String, String> map = this.userStatus;
        if (map == null) {
            this.userStatus = new HashMap();
            return false;
        }
        String str2 = map.get(str);
        return !JCCoreHttpInterface.isNull(str2) && "on".equals(str2);
    }

    public boolean isHasTopicOnline(String str) {
        Map<String, String> map = this.userStatus;
        if (map != null) {
            return !JCCoreHttpInterface.isNull(map.get(str));
        }
        this.userStatus = new HashMap();
        return false;
    }

    public void updateTopicOnline(String str, String str2) {
        if (this.userStatus == null) {
            this.userStatus = new HashMap();
        }
        this.userStatus.put(str, str2);
    }

    public boolean isReconnecting() {
        Connection connection = this.mConnection;
        if (connection != null) {
            return connection.getReconnecting().booleanValue();
        }
        return false;
    }
}
