package com.tomatolive.library.http.utils;

import android.support.annotation.AbstractC0208af;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.tomatolive.library.http.exception.ServerException;
import com.tomatolive.library.utils.AppUtils;
import java.io.IOException;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;

/* loaded from: classes5.dex */
public class CustomGsonResponseBodyConverter<T> implements AbstractC21763g<AbstractC19979ae, T> {
    private final TypeAdapter<T> adapter;
    private final Gson gson;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomGsonResponseBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.gson = gson;
        this.adapter = typeAdapter;
    }

    /* JADX WARN: Finally extract failed */
    public T convert(@AbstractC0208af AbstractC19979ae aeVar) throws IOException {
        String g = aeVar.m8496g();
        JsonParser jsonParser = new JsonParser();
        if (isEncrypt(jsonParser, g)) {
            EncryptHttpResultModel encryptHttpResultModel = (EncryptHttpResultModel) this.gson.fromJson(g, (Class<Object>) EncryptHttpResultModel.class);
            ResultMode resultMode = new ResultMode();
            resultMode.code = encryptHttpResultModel.getCode();
            resultMode.msg = encryptHttpResultModel.getMessage();
            String jsonData = encryptHttpResultModel.getJsonData();
            if (jsonParser.parse(jsonData).isJsonArray()) {
                resultMode.data = new JsonParser().parse(jsonData).getAsJsonArray();
            } else {
                resultMode.data = new JsonParser().parse(jsonData).getAsJsonObject();
            }
            g = this.gson.toJson(resultMode);
        }
        try {
            ResultMode resultMode2 = (ResultMode) this.gson.fromJson(g, (Class<Object>) ResultMode.class);
            if (resultMode2 != null && AppUtils.isTokenInvalidErrorCode(resultMode2.getCode())) {
                aeVar.close();
                throw new ServerException(resultMode2.getCode(), resultMode2.getMsg());
            }
            T fromJson = this.adapter.fromJson(g);
            aeVar.close();
            return fromJson;
        } catch (Throwable th) {
            aeVar.close();
            throw th;
        }
    }

    private boolean isEncrypt(JsonParser jsonParser, String str) {
        try {
            String json = this.gson.toJson(((ResultMode) this.gson.fromJson(str, (Class<Object>) ResultMode.class)).data);
            if (!jsonParser.parse(json).isJsonArray() && jsonParser.parse(json).getAsJsonObject().size() == 2 && jsonParser.parse(json).getAsJsonObject().has(TransferTable.f7663g)) {
                return jsonParser.parse(json).getAsJsonObject().has("data");
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class ResultMode {
        private int code;
        private Object data;
        private String msg;

        private ResultMode() {
            this.code = 0;
        }

        public int getCode() {
            return this.code;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public Object getData() {
            return this.data;
        }

        public void setData(Object obj) {
            this.data = obj;
        }
    }
}
