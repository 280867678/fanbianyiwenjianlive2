package co.tinode.tinodesdk.p041db;

import android.database.Cursor;
import android.text.SpannableString;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Storage;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.model.DefaultUser;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerData;
import java.util.Date;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.commons.models.IUser;

/* renamed from: co.tinode.tinodesdk.db.StoredMessage */
/* loaded from: classes3.dex */
public class StoredMessage extends MsgServerData implements Storage.Message, IMessage {
    private long duration;

    /* renamed from: id */
    public long f3951id;
    boolean isLight;
    public boolean isShowDateTitle;
    public JSONObject json;
    private IMessage.MessageStatus mMsgStatus;
    private String mediaFilePath;
    private int messagetype;
    private String progress;
    SpannableString spannableString;
    public int status;
    private String text;
    private String timeString;
    public long topicId;
    private IUser user;
    public long userId;

    @Override // p477jc.imui.commons.models.IMessage
    public HashMap<String, String> getExtras() {
        return null;
    }

    public StoredMessage() {
        this.isShowDateTitle = false;
        this.isLight = false;
        this.mMsgStatus = IMessage.MessageStatus.CREATED;
    }

    public StoredMessage(MsgServerData msgServerData) {
        this.isShowDateTitle = false;
        this.isLight = false;
        this.mMsgStatus = IMessage.MessageStatus.CREATED;
        this.f3951id = msgServerData.msgId;
        this.topic = msgServerData.topic;
        this.head = msgServerData.head;
        this.from = msgServerData.from;
        this.f3987ts = msgServerData.f3987ts;
        this.seq = msgServerData.seq;
        this.content = msgServerData.content;
        this.msgType = testMsgType(this.content == null ? "" : this.content.toString());
        this.orderId = msgServerData.orderId;
        this.type = msgServerData.type;
        this.workOrderId = msgServerData.workOrderId;
    }

    public StoredMessage(MsgServerData msgServerData, int i) {
        this(msgServerData);
        this.status = i;
    }

    public StoredMessage(String str, int i) {
        this.isShowDateTitle = false;
        this.isLight = false;
        this.mMsgStatus = IMessage.MessageStatus.CREATED;
        this.text = str;
        this.type = i;
        this.f3951id = UUID.randomUUID().getLeastSignificantBits();
    }

    public static StoredMessage readMessage(Cursor cursor) {
        StoredMessage storedMessage = new StoredMessage();
        storedMessage.f3951id = cursor.getLong(0);
        storedMessage.topicId = cursor.getLong(1);
        storedMessage.userId = cursor.getLong(2);
        storedMessage.status = cursor.getInt(3);
        storedMessage.from = cursor.getString(4);
        storedMessage.f3987ts = new Date(cursor.getLong(5));
        storedMessage.seq = cursor.getInt(6);
        storedMessage.orderId = cursor.getString(8);
        storedMessage.type = cursor.getInt(9);
        storedMessage.workOrderId = cursor.getString(10);
        storedMessage.content = (Drafty) BaseDb.deserialize(cursor.getString(7));
        if (storedMessage.content != null) {
            storedMessage.msgType = storedMessage.testMsgType(storedMessage.content.toString());
        } else {
            storedMessage.msgType = 0;
        }
        return storedMessage;
    }

    public static StoredMessage readMessageSearch(Cursor cursor) {
        StoredMessage storedMessage = new StoredMessage();
        storedMessage.f3951id = cursor.getLong(0);
        storedMessage.topicId = cursor.getLong(1);
        storedMessage.userId = cursor.getLong(2);
        storedMessage.status = cursor.getInt(3);
        storedMessage.from = cursor.getString(4);
        storedMessage.f3987ts = new Date(cursor.getLong(5));
        storedMessage.seq = cursor.getInt(6);
        storedMessage.orderId = cursor.getString(8);
        storedMessage.type = cursor.getInt(9);
        storedMessage.workOrderId = cursor.getString(10);
        storedMessage.content = (Drafty) BaseDb.deserialize(cursor.getString(7));
        if (storedMessage.content != null) {
            storedMessage.msgType = storedMessage.testMsgType(storedMessage.content.toString());
        } else {
            storedMessage.msgType = 0;
        }
        if (cursor.getColumnIndex("name") > 0) {
            storedMessage.topic = cursor.getString(cursor.getColumnIndex("name"));
        }
        return storedMessage;
    }

    public static StoredMessage readMessage(Drafty drafty) {
        StoredMessage storedMessage = new StoredMessage();
        storedMessage.content = drafty;
        storedMessage.msgType = storedMessage.testMsgType(storedMessage.content.toString());
        return storedMessage;
    }

    public boolean isLight() {
        return this.isLight;
    }

    public void setLight(boolean z) {
        this.isLight = z;
    }

    public static int readSeqId(Cursor cursor) {
        return cursor.getInt(0);
    }

    public boolean isMine() {
        return BaseDb.isMe(this.from);
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public Object getContent() {
        return this.content;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public long getId() {
        return this.f3951id;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public int getSeqId() {
        return this.seq;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public boolean isDraft() {
        return this.status == 1;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public boolean isReady() {
        return this.status == 2;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public boolean isDeleted() {
        int i = this.status;
        return i == 6 || i == 5;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public boolean isDeleted(boolean z) {
        if (z) {
            if (this.status == 5) {
                return true;
            }
        } else if (this.status == 6) {
            return true;
        }
        return false;
    }

    @Override // co.tinode.tinodesdk.Storage.Message
    public boolean isSynced() {
        return this.status == 4;
    }

    public int testMsgType(String str) {
        JSONObject parJson = JCCoreHttpInterface.parJson(str);
        if (parJson != null) {
            try {
                int i = parJson.isNull("msgType") ? 0 : parJson.getInt("msgType");
                this.json = parJson;
                return i;
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public void putJsonString(String str, String str2) {
        JSONObject jSONObject = this.json;
        if (jSONObject != null) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void putJsonLong(String str, long j) {
        JSONObject jSONObject = this.json;
        if (jSONObject != null) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void putJsonInteger(String str, int i) {
        JSONObject jSONObject = this.json;
        if (jSONObject != null) {
            try {
                jSONObject.put(str, i);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public Drafty json2Drafty() {
        if (this.json == null) {
            return new Drafty();
        }
        return Drafty.parseOrder(this.orderId, this.type, this.json.toString());
    }

    public String getJsonString(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return "";
        }
        try {
            return jSONObject.isNull(str) ? "" : this.json.getString(str);
        } catch (Exception unused) {
            return "";
        }
    }

    public int getJsonInteger(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return 0;
        }
        try {
            if (jSONObject.isNull(str)) {
                return 0;
            }
            return this.json.getInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public long getJsonLong(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return 0L;
        }
        try {
            if (jSONObject.isNull(str)) {
                return 0L;
            }
            return this.json.getLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public JSONArray getJsonArray(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return new JSONArray();
        }
        try {
            return jSONObject.isNull(str) ? new JSONArray() : this.json.getJSONArray(str);
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    public JSONObject getJsonObject(String str) {
        JSONObject jSONObject = this.json;
        if (jSONObject == null) {
            return new JSONObject();
        }
        try {
            return jSONObject.isNull(str) ? new JSONObject() : this.json.getJSONObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public String getFromEnd() {
        if (JCCoreHttpInterface.isNull(this.from)) {
            return "";
        }
        if (this.from.startsWith(Tinode.TOPIC_USR_PREFIX)) {
            return this.from.substring(3);
        }
        return this.from;
    }

    public boolean isShowDateTitle() {
        return this.isShowDateTitle;
    }

    public void setShowDateTitle(boolean z) {
        this.isShowDateTitle = z;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getMsgId() {
        return String.valueOf(this.f3951id);
    }

    @Override // p477jc.imui.commons.models.IMessage
    public IUser getFromUser() {
        IUser iUser = this.user;
        return iUser == null ? new DefaultUser("0", "user1", null) : iUser;
    }

    public void setUserInfo(IUser iUser) {
        this.user = iUser;
    }

    public void setMediaFilePath(String str) {
        this.mediaFilePath = str;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public long getDuration() {
        return this.duration;
    }

    public void setProgress(String str) {
        this.progress = str;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getProgress() {
        return this.progress;
    }

    public void setTimeString(String str) {
        this.timeString = str;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getTimeString() {
        return this.timeString;
    }

    public void setType(int i) {
        if (i < 0 || i > 12) {
            this.messagetype = i;
            return;
        }
        throw new IllegalArgumentException("Message type should not take the value between 0 and 12");
    }

    public void setTypeBuildIn(int i) {
        this.messagetype = i;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public int getType() {
        return this.messagetype;
    }

    public void setMessageStatus(IMessage.MessageStatus messageStatus) {
        this.mMsgStatus = messageStatus;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public IMessage.MessageStatus getMessageStatus() {
        return this.mMsgStatus;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }

    public SpannableString getSpannableString() {
        return this.spannableString;
    }

    public void setSpannableString(SpannableString spannableString) {
        this.spannableString = spannableString;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getMediaFilePath() {
        return this.mediaFilePath;
    }
}
