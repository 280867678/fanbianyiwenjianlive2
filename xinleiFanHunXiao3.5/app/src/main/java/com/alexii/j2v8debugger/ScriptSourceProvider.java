package com.alexii.j2v8debugger;

import java.util.Collection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m104d2 = {"Lcom/alexii/j2v8debugger/ScriptSourceProvider;", "", "allScriptIds", "", "", "getAllScriptIds", "()Ljava/util/Collection;", "getSource", "scriptId", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public interface ScriptSourceProvider {
    @NotNull
    Collection<String> getAllScriptIds();

    @NotNull
    String getSource(@NotNull String str);
}
