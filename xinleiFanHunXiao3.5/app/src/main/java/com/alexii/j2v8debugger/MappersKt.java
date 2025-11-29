package com.alexii.j2v8debugger;

import com.seven.movie.commonservice.api.ApiConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u001a$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\tH\u0000\u001a\u0012\u0010\n\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000e"}, m104d2 = {"scriptsDomain", "", "scriptsUrlBase", "getScriptsUrlBase", "()Ljava/lang/String;", "replaceScriptId", "Lorg/json/JSONObject;", ApiConstant.FROM, "scriptMap", "", "scriptIdToUrl", "scriptId", "urlToScriptId", "url", "j2v8-debugger_release"}, m103k = 2, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class MappersKt {
    private static final String scriptsDomain = "http://app/";

    @NotNull
    public static final JSONObject replaceScriptId(@NotNull JSONObject from, @NotNull Map<String, String> scriptMap) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(scriptMap, "scriptMap");
        Regex regex = new Regex("\"scriptId\":\"(\\d+)\"");
        String jSONObject = from.toString();
        Intrinsics.checkExpressionValueIsNotNull(jSONObject, "from.toString()");
        return new JSONObject(regex.replace(jSONObject, new MappersKt$replaceScriptId$to$1(scriptMap)));
    }

    private static final String getScriptsUrlBase() {
        return scriptsDomain + StethoHelper.INSTANCE.getScriptsPathPrefix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scriptIdToUrl(String str) {
        return getScriptsUrlBase() + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String urlToScriptId(String str) {
        String removePrefix;
        if (str == null) {
            return null;
        }
        removePrefix = StringsKt__StringsKt.removePrefix(str, (CharSequence) getScriptsUrlBase());
        return removePrefix;
    }
}
