package com.huawei.hms.push;

import android.util.SparseArray;
import com.tencent.imsdk.BaseConstants;

/* compiled from: ErrorEnum.java */
/* renamed from: com.huawei.hms.push.d */
/* loaded from: classes.dex */
public enum EnumC3426d {
    SUCCESS(0, 0, "success"),
    ERROR_NO_TOKEN(800000000, 907122030, "token missing"),
    ERROR_NO_TOKENSIGN(800000001, 907122032, "token invalid"),
    ERROR_NO_NETWORK(800000002, 907122031, "no network"),
    ERROR_SERVICE_NOT_AVAILABLE(800000003, 907122046, "service not available"),
    ERROR_PUSH_SERVER(800000004, 907122047, "push server error"),
    ERROR_UNKNOWN(800000005, 907122045, "unknown error"),
    ERROR_NO_RIGHT(800100000, 907122036, "no right"),
    ERROR_NO_CONNECTION_ID(800100001, 907122037, "get token error"),
    ERROR_LENGTH(800100002, 907122037, "get token error"),
    ERROR_NO_DEVICE_ID_TYPE(800100003, 907122037, "get token error"),
    ERROR_NOT_ALLOW_CROSS_APPLY(800100006, 907122053, "Failed to apply for the token. Cross-region application is not allowed."),
    ERROR_TOKEN_DECRYPT(800200001, 907122032, "token invalid"),
    ERROR_TOKENSIGN_VALID(800200002, 907122032, "token invalid"),
    ERROR_TOPIC_EXCEED(800200003, 907122034, "topic exceed"),
    ERROR_TOPIC_SEND(800200004, 907122035, "topic send error"),
    ERROR_STORAGE_LOCATION_EMPTY(800200005, 907122038, "storage location is empty or invalid"),
    ERROR_SIZE(800300000, 907122041, "message size error"),
    ERROR_INVALID_PARAMETERS(800300001, 907122042, "parameter invalid"),
    ERROR_TOO_MANY_MESSAGES(800300002, 907122043, "too many messages"),
    ERROR_TTL_EXCEEDED(800300003, 907122044, "ttl exceed"),
    ERROR_UPSTREAM_TOKEN_DECRYPT(800300004, 907122032, "token invalid"),
    ERROR_UPSTREAM_TOKENSIGN_VALID(800300005, 907122032, "token invalid"),
    ERROR_UPSTREAM_DEVICE_NOT_IN_GROUP(800300006, 907122057, "device not in device group"),
    ERROR_UPSTREAM_STORAGE_LOCATION_EMPTY(800300007, 907122038, "storage location is empty or invalid"),
    ERROR_CACHE_SIZE_EXCEED(800300008, 907122058, "cache size exceeds threshold"),
    ERROR_MSG_CACHE(800300009, 907122059, "message is cached"),
    ERROR_APP_SERVER_NOT_ONLINE(800300010, 907122060, "app server is not online."),
    ERROR_OVER_FLOW_CONTROL_SIZE(800300011, 907122061, "frequency of message is over flow control size."),
    ERROR_OVER_FLOW_CONTROL_SIZE_SELF_MAPPING(907122061, 907122061, "frequency of message is over flow control size."),
    ERROR_PUSH_ARGUMENTS_INVALID(807135000, 907135000, "arguments invalid"),
    ERROR_PUSH_INTERNAL_ERROR(807135001, 907135001, "internal error"),
    ERROR_PUSH_NAMING_INVALID(807135002, 907135002, "naming invalid"),
    ERROR_PUSH_CLIENT_API_INVALID(807135003, 907135003, "client api invalid"),
    ERROR_PUSH_EXECUTE_TIMEOUT(807135004, 907135004, "execute timeout"),
    ERROR_PUSH_NOT_IN_SERVICE(807135005, 907135005, "not int service"),
    ERROR_SPUSH_ESSION_INVALID(807135006, 907135006, "session invalid"),
    ERROR_ARGUMENTS_INVALID(907135000, 907135000, "arguments invalid"),
    ERROR_INTERNAL_ERROR(907135001, 907135001, "internal error"),
    ERROR_NAMING_INVALID(907135002, 907135002, "naming invalid"),
    ERROR_CLIENT_API_INVALID(907135003, 907135003, "client api invalid"),
    ERROR_EXECUTE_TIMEOUT(907135004, 907135004, "execute timeout"),
    ERROR_NOT_IN_SERVICE(907135005, 907135005, "not int service"),
    ERROR_SESSION_INVALID(907135006, 907135006, "session invalid"),
    ERROR_API_NOT_SPECIFIED(1002, 1002, "API not specified"),
    ERROR_GET_SCOPE_ERROR(907135700, 907135700, "get scope error"),
    ERROR_SCOPE_LIST_EMPTY(907135701, 907135701, "scope list empty"),
    ERROR_CERT_FINGERPRINT_EMPTY(907135702, 907135702, "certificate fingerprint empty"),
    ERROR_PERMISSION_LIST_EMPTY(907135703, 907135703, "permission list empty"),
    ERROR_AUTH_INFO_NOT_EXIST(BaseConstants.ERR_SERIALIZE_REQ_FAILED, BaseConstants.ERR_SERIALIZE_REQ_FAILED, "auth info not exist"),
    ERROR_CERT_FINGERPRINT_ERROR(BaseConstants.ERR_NO_SUCC_RESULT, BaseConstants.ERR_NO_SUCC_RESULT, "certificate fingerprint error"),
    ERROR_PERMISSION_NOT_EXIST(BaseConstants.ERR_INVALID_CONVERSATION, BaseConstants.ERR_INVALID_CONVERSATION, "permission not exist"),
    ERROR_PERMISSION_NOT_AUTHORIZED(BaseConstants.ERR_LOADMSG_FAILED, BaseConstants.ERR_LOADMSG_FAILED, "permission not authorized"),
    ERROR_PERMISSION_EXPIRED(BaseConstants.ERR_FILE_TRANS_AUTH_FAILED, BaseConstants.ERR_FILE_TRANS_AUTH_FAILED, "permission expired"),
    ERROR_HMS_CLIENT_API(907122048, 907122048, "HMS client api invalid"),
    ERROR_OPERATION_NOT_SUPPORTED(907122049, 907122049, "operation not supported"),
    ERROR_NO_RIGHT_SELF_MAPPING(907122011, 907122036, "no push right"),
    ERROR_NO_TOKEN_SIGN_SELF_MAPPING(907122032, 907122032, "token invalid"),
    ERROR_INVALID_PARAMETERS_SELF_MAPPING(907122042, 907122042, "parameter invalid"),
    ERROR_SIZE_SELF_MAPPING(907122041, 907122041, "message size error"),
    ERROR_PUSH_SERVER_SELF_MAPPING(907122047, 907122047, "push server error"),
    ERROR_HMS_CLIENT_API_SELF_MAPPING(907122048, 907122048, "push service not connected"),
    ERROR_DEVICE_NOT_IN_GROUP_SELF_MAPPING(907122057, 907122057, "device not in device group"),
    ERROR_HMS_DEVICE_AUTH_FAILED_SELF_MAPPING(907122051, 907122051, "device certificate auth fail"),
    ERROR_TOPIC_EXCEED_SELF_MAPPING(907122034, 907122034, "topic exceed"),
    ERROR_TOPIC_SEND_SELF_MAPPING(907122035, 907122035, "topic send error"),
    ERROR_STORAGE_LOCATION_EMPTY_MAPPING(907122038, 907122038, "storage location is empty or invalid"),
    ERROR_BIND_SERVICE_SELF_MAPPING(907122052, 907122052, "bind service failed."),
    ERROR_NO_TOKEN_SELF_MAPPING(907122030, 907122030, "token missing"),
    ERROR_AUTO_INITIALIZING(907122054, 907122054, "push kit initializing, try again later"),
    ERROR_RETRY_LATER_SELF_MAPPING(907122055, 907122055, "System busy, please retry later."),
    ERROR_SEND_SELF_MAPPING(907122056, 907122056, "send error."),
    ERROR_NO_NETWORK_OLD(907122005, 907122031, "no network"),
    ERROR_PUSH_SERVER_OLD(907122017, 907122047, "push server error"),
    ERROR_NO_TOKEN_OLD(907122019, 907122030, "token missing"),
    ERROR_RESTRICT_GET_TOKEN(800100014, 907122065, "restrict get token");
    

    /* renamed from: ay */
    private static final SparseArray<EnumC3426d> f16141ay = new SparseArray<>();

    /* renamed from: aA */
    private int f16167aA;

    /* renamed from: aB */
    private String f16168aB;

    /* renamed from: az */
    private int f16169az;

    static {
        EnumC3426d[] values;
        for (EnumC3426d dVar : values()) {
            f16141ay.put(dVar.f16169az, dVar);
        }
    }

    EnumC3426d(int i, int i2, String str) {
        this.f16169az = i;
        this.f16167aA = i2;
        this.f16168aB = str;
    }

    /* renamed from: a */
    public int m8181a() {
        return this.f16169az;
    }

    /* renamed from: b */
    public int m8179b() {
        return this.f16167aA;
    }

    /* renamed from: c */
    public String m8178c() {
        return this.f16168aB;
    }

    /* renamed from: a */
    public static EnumC3426d m8180a(int i) {
        return f16141ay.get(i, ERROR_UNKNOWN);
    }
}
