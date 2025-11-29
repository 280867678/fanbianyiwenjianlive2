package com.alexii.j2v8debugger;

import android.content.Context;
import com.alexii.j2v8debugger.utils.LoggerKt;
import com.facebook.stetho.InspectorModulesProvider;
import com.facebook.stetho.Stetho;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.module.Debugger;
import com.facebook.stetho.inspector.protocol.module.Runtime;
import com.seven.movie.common.utils.IOUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J \u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J(\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$J*\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007J\u0018\u0010'\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0016\u0010(\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m104d2 = {"Lcom/alexii/j2v8debugger/StethoHelper;", "", "()V", "debugger", "Lcom/alexii/j2v8debugger/Debugger;", "runtime", "Lcom/alexii/j2v8debugger/Runtime;", "value", "", "scriptsPathPrefix", "getScriptsPathPrefix", "()Ljava/lang/String;", "setScriptsPathPrefix", "(Ljava/lang/String;)V", "v8ExecutorRef", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ExecutorService;", "v8MessengerRef", "Lcom/alexii/j2v8debugger/V8Messenger;", "bindV8DebuggerToChromeDebugger", "", "chromeDebugger", "chromeRuntime", "v8Executor", "v8Messenger", "bindV8ToChromeDebuggerIfReady", "defaultInspectorModulesProvider", "Lcom/facebook/stetho/InspectorModulesProvider;", "context", "Landroid/content/Context;", "scriptSourceProvider", "Lcom/alexii/j2v8debugger/ScriptSourceProvider;", "getDefaultInspectorModules", "", "Lcom/facebook/stetho/inspector/protocol/ChromeDevtoolsDomain;", "factory", "Lcom/facebook/stetho/inspector/console/RuntimeReplFactory;", "getDefaultInspectorModulesWithDebugger", "getInspectorModules", "initializeDebugger", "initializeWithV8Messenger", "notifyScriptsChanged", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class StethoHelper {
    private static Debugger debugger;
    private static Runtime runtime;
    private static WeakReference<ExecutorService> v8ExecutorRef;
    private static WeakReference<V8Messenger> v8MessengerRef;
    public static final StethoHelper INSTANCE = new StethoHelper();
    @NotNull
    private static String scriptsPathPrefix = "";

    @JvmOverloads
    @NotNull
    public final Iterable<ChromeDevtoolsDomain> getInspectorModules(@NotNull Context context, @NotNull ScriptSourceProvider scriptSourceProvider) {
        return getInspectorModules$default(this, context, scriptSourceProvider, null, 4, null);
    }

    private StethoHelper() {
    }

    @NotNull
    public final String getScriptsPathPrefix() {
        return scriptsPathPrefix;
    }

    public final void setScriptsPathPrefix(@NotNull String value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        scriptsPathPrefix = IOUtils.DIR_SEPARATOR_UNIX + value + IOUtils.DIR_SEPARATOR_UNIX;
    }

    @JvmStatic
    public static final void initializeDebugger(@NotNull Context context, @NotNull ScriptSourceProvider scriptSourceProvider) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        Stetho.initialize(Stetho.newInitializerBuilder(context).enableDumpapp(Stetho.defaultDumperPluginsProvider(context)).enableWebKitInspector(defaultInspectorModulesProvider(context, scriptSourceProvider)).build());
    }

    @JvmStatic
    @NotNull
    public static final InspectorModulesProvider defaultInspectorModulesProvider(@NotNull final Context context, @NotNull final ScriptSourceProvider scriptSourceProvider) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        return new InspectorModulesProvider() { // from class: com.alexii.j2v8debugger.StethoHelper$defaultInspectorModulesProvider$1
            @Override // com.facebook.stetho.InspectorModulesProvider
            @NotNull
            public final Iterable<ChromeDevtoolsDomain> get() {
                return StethoHelper.getInspectorModules$default(StethoHelper.INSTANCE, context, scriptSourceProvider, null, 4, null);
            }
        };
    }

    public static /* synthetic */ Iterable getInspectorModules$default(StethoHelper stethoHelper, Context context, ScriptSourceProvider scriptSourceProvider, RuntimeReplFactory runtimeReplFactory, int i, Object obj) {
        if ((i & 4) != 0) {
            runtimeReplFactory = null;
        }
        return stethoHelper.getInspectorModules(context, scriptSourceProvider, runtimeReplFactory);
    }

    @JvmOverloads
    @NotNull
    public final Iterable<ChromeDevtoolsDomain> getInspectorModules(@NotNull Context context, @NotNull ScriptSourceProvider scriptSourceProvider, @Nullable RuntimeReplFactory runtimeReplFactory) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        try {
            return getDefaultInspectorModulesWithDebugger(context, scriptSourceProvider, runtimeReplFactory);
        } catch (Throwable th) {
            LoggerKt.getLogger().m2516e(Debugger.TAG, "Unable to init Stetho with V8 Debugger. Default set-up will be used", th);
            return getDefaultInspectorModules(context, runtimeReplFactory);
        }
    }

    public static /* synthetic */ Iterable getDefaultInspectorModulesWithDebugger$default(StethoHelper stethoHelper, Context context, ScriptSourceProvider scriptSourceProvider, RuntimeReplFactory runtimeReplFactory, int i, Object obj) {
        if ((i & 4) != 0) {
            runtimeReplFactory = null;
        }
        return stethoHelper.getDefaultInspectorModulesWithDebugger(context, scriptSourceProvider, runtimeReplFactory);
    }

    @NotNull
    public final Iterable<ChromeDevtoolsDomain> getDefaultInspectorModulesWithDebugger(@NotNull Context context, @NotNull ScriptSourceProvider scriptSourceProvider, @Nullable RuntimeReplFactory runtimeReplFactory) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        Iterable<ChromeDevtoolsDomain> defaultInspectorModules = getDefaultInspectorModules(context, runtimeReplFactory);
        ArrayList arrayList = new ArrayList();
        for (ChromeDevtoolsDomain chromeDevtoolsDomain : defaultInspectorModules) {
            if ((!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Debugger.class), Reflection.getOrCreateKotlinClass(chromeDevtoolsDomain.getClass()))) && (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Runtime.class), Reflection.getOrCreateKotlinClass(chromeDevtoolsDomain.getClass())))) {
                arrayList.add(chromeDevtoolsDomain);
            }
        }
        debugger = new Debugger(scriptSourceProvider);
        runtime = new Runtime(runtimeReplFactory);
        Debugger debugger2 = debugger;
        if (debugger2 == null) {
            Intrinsics.throwNpe();
        }
        arrayList.add(debugger2);
        Runtime runtime2 = runtime;
        if (runtime2 == null) {
            Intrinsics.throwNpe();
        }
        arrayList.add(runtime2);
        bindV8ToChromeDebuggerIfReady();
        return arrayList;
    }

    public final void initializeWithV8Messenger(@NotNull V8Messenger v8Messenger, @NotNull ExecutorService v8Executor) {
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
        Intrinsics.checkParameterIsNotNull(v8Executor, "v8Executor");
        v8MessengerRef = new WeakReference<>(v8Messenger);
        v8ExecutorRef = new WeakReference<>(v8Executor);
        bindV8ToChromeDebuggerIfReady();
    }

    public final void notifyScriptsChanged() {
        Debugger debugger2 = debugger;
        if (debugger2 != null) {
            debugger2.onScriptsChanged$j2v8_debugger_release();
        }
    }

    private final void bindV8ToChromeDebuggerIfReady() {
        WeakReference<V8Messenger> weakReference = v8MessengerRef;
        ExecutorService executorService = null;
        V8Messenger v8Messenger = weakReference != null ? weakReference.get() : null;
        WeakReference<ExecutorService> weakReference2 = v8ExecutorRef;
        if (weakReference2 != null) {
            executorService = weakReference2.get();
        }
        boolean z = (debugger == null || runtime == null) ? false : true;
        if (v8Messenger != null && executorService != null && z) {
            Debugger debugger2 = debugger;
            if (debugger2 == null) {
                Intrinsics.throwNpe();
            }
            Runtime runtime2 = runtime;
            if (runtime2 == null) {
                Intrinsics.throwNpe();
            }
            bindV8DebuggerToChromeDebugger(debugger2, runtime2, executorService, v8Messenger);
        }
    }

    private final void bindV8DebuggerToChromeDebugger(Debugger debugger2, Runtime runtime2, ExecutorService executorService, V8Messenger v8Messenger) {
        debugger2.initialize(executorService, v8Messenger);
        runtime2.initialize(v8Messenger);
    }

    private final Iterable<ChromeDevtoolsDomain> getDefaultInspectorModules(Context context, RuntimeReplFactory runtimeReplFactory) {
        Iterable<ChromeDevtoolsDomain> finish = new Stetho.DefaultInspectorModulesBuilder(context).runtimeRepl(runtimeReplFactory).finish();
        Intrinsics.checkExpressionValueIsNotNull(finish, "Stetho.DefaultInspectorM…ry)\n            .finish()");
        return finish;
    }
}
