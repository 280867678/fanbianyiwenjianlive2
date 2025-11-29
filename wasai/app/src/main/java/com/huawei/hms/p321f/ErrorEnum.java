package com.huawei.hms.p321f;

import android.util.SparseArray;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.support.api.p337a.Status;
import com.tencent.imsdk.BaseConstants;

/* renamed from: com.huawei.hms.f.a */
/* loaded from: classes.dex */
public enum ErrorEnum {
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
    ERROR_NO_RIGHT_SELF_MAPPING(907122011, 907122036, "no push right"),
    ERROR_MAIN_THREAD(907122050, 907122050, "operation in MAIN thread prohibited"),
    ERROR_NO_NETWORK_OLD(907122005, 907122031, "no network"),
    ERROR_NO_RIGHT_OLD(907122011, 907122036, "no right"),
    ERROR_NO_CONNECTION_ID_OLD(907122012, 907122037, "get token error"),
    ERROR_LENGTH_OLD(907122013, 907122037, "get token error"),
    ERROR_NO_DEVICE_ID_TYPE_OLD(907122014, 907122037, "get token error"),
    ERROR_PUSH_SERVER_OLD(907122017, 907122047, "push server error"),
    ERROR_NO_TOKEN_OLD(907122019, 907122030, "token missing"),
    ERROR_RESTRICT_GET_TOKEN(800100014, 907122065, "restrict get token");
    

    /* renamed from: X */
    private static final SparseArray<ErrorEnum> f15601X = new SparseArray<>();

    /* renamed from: Y */
    private int f15629Y;

    /* renamed from: Z */
    private int f15630Z;

    /* renamed from: aa */
    private String f15631aa;

    static {
        ErrorEnum[] values;
        for (ErrorEnum aVar : values()) {
            f15601X.put(aVar.f15629Y, aVar);
        }
    }

    ErrorEnum(int i, int i2, String str) {
        this.f15629Y = i;
        this.f15630Z = i2;
        this.f15631aa = str;
    }

    /* renamed from: a */
    public int m9010a() {
        return this.f15630Z;
    }

    /* renamed from: b */
    public String m9007b() {
        return this.f15631aa;
    }

    /* renamed from: a */
    public static ErrorEnum m9009a(int i) {
        return f15601X.get(i, ERROR_UNKNOWN);
    }

    /* renamed from: a */
    public static ApiException m9008a(ErrorEnum aVar) {
        return new ApiException(new Status(aVar.m9010a(), aVar.m9007b()));
    }
}
