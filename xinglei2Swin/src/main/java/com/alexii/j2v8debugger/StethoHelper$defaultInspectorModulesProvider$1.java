package com.alexii.j2v8debugger;

import android.content.Context;
import com.facebook.stetho.InspectorModulesProvider;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/facebook/stetho/inspector/protocol/ChromeDevtoolsDomain;", "get"}, k = 3, mv = {1, 1, 16})
final class StethoHelper$defaultInspectorModulesProvider$1 implements InspectorModulesProvider {
    final /* synthetic */ Context $context;
    final /* synthetic */ ScriptSourceProvider $scriptSourceProvider;

    StethoHelper$defaultInspectorModulesProvider$1(Context context, ScriptSourceProvider scriptSourceProvider) {
        this.$context = context;
        this.$scriptSourceProvider = scriptSourceProvider;
    }

    @NotNull
    public final Iterable<ChromeDevtoolsDomain> get() {
        return StethoHelper.getInspectorModules$default(StethoHelper.INSTANCE, this.$context, this.$scriptSourceProvider, null, 4, null);
    }
}
