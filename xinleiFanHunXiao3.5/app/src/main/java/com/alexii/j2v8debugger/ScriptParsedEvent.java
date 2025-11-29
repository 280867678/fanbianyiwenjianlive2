package com.alexii.j2v8debugger;

import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/alexii/j2v8debugger/ScriptParsedEvent;", "", "scriptId", "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class ScriptParsedEvent {
    @JvmField
    @JsonProperty
    @NotNull
    public final String scriptId;
    @JvmField
    @JsonProperty
    @NotNull
    public final String url;

    public ScriptParsedEvent(@NotNull String scriptId, @NotNull String url) {
        Intrinsics.checkParameterIsNotNull(scriptId, "scriptId");
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.scriptId = scriptId;
        this.url = url;
    }

    public /* synthetic */ ScriptParsedEvent(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MappersKt.scriptIdToUrl(str) : str2);
    }
}
