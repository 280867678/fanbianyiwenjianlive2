package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0005J\u0014\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@JF\u0010A\u001a\u00020=26\u0010B\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010C\u001a\u00020\u0005Jp\u0010D\u001a\u00020=2`\u0010B\u001a\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010F\u001a\u00020%2\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0005J\u001e\u0010H\u001a\u00020=2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u0002002\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u0005R6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0001\u0010\f\u001a~\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r0\u0004j>\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bRë\u0001\u0010\u0017\u001aÒ\u0001\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00180\u0004jh\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u0018`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR6\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR6\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR6\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR6\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR6\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR6\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000200`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000bR\u001a\u00103\u001a\u00020\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R6\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002090\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000209`\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000b¨\u0006N"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "", "()V", "dynamicBoringLayoutText", "Ljava/util/HashMap;", "", "Landroid/text/BoringLayout;", "Lkotlin/collections/HashMap;", "getDynamicBoringLayoutText$TomatoLiveLibrary_zmRelease", "()Ljava/util/HashMap;", "setDynamicBoringLayoutText$TomatoLiveLibrary_zmRelease", "(Ljava/util/HashMap;)V", "dynamicDrawer", "Lkotlin/Function2;", "Landroid/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "", "frameIndex", "", "getDynamicDrawer$TomatoLiveLibrary_zmRelease", "setDynamicDrawer$TomatoLiveLibrary_zmRelease", "dynamicDrawerSized", "Lkotlin/Function4;", "width", "height", "getDynamicDrawerSized$TomatoLiveLibrary_zmRelease", "setDynamicDrawerSized$TomatoLiveLibrary_zmRelease", "dynamicHidden", "getDynamicHidden$TomatoLiveLibrary_zmRelease", "setDynamicHidden$TomatoLiveLibrary_zmRelease", "dynamicIClickArea", "Lcom/slzhibo/library/ui/view/widget/svga/IClickAreaListener;", "getDynamicIClickArea$TomatoLiveLibrary_zmRelease", "setDynamicIClickArea$TomatoLiveLibrary_zmRelease", "dynamicImage", "Landroid/graphics/Bitmap;", "getDynamicImage$TomatoLiveLibrary_zmRelease", "setDynamicImage$TomatoLiveLibrary_zmRelease", "dynamicStaticLayoutText", "Landroid/text/StaticLayout;", "getDynamicStaticLayoutText$TomatoLiveLibrary_zmRelease", "setDynamicStaticLayoutText$TomatoLiveLibrary_zmRelease", "dynamicText", "getDynamicText$TomatoLiveLibrary_zmRelease", "setDynamicText$TomatoLiveLibrary_zmRelease", "dynamicTextPaint", "Landroid/text/TextPaint;", "getDynamicTextPaint$TomatoLiveLibrary_zmRelease", "setDynamicTextPaint$TomatoLiveLibrary_zmRelease", "isTextDirty", "isTextDirty$TomatoLiveLibrary_zmRelease", "()Z", "setTextDirty$TomatoLiveLibrary_zmRelease", "(Z)V", "mClickMap", "", "getMClickMap$TomatoLiveLibrary_zmRelease", "setMClickMap$TomatoLiveLibrary_zmRelease", "clearDynamicObjects", "", "setClickArea", "clickKey", "", "setDynamicDrawer", "drawer", "forKey", "setDynamicDrawerSized", "setDynamicImage", "bitmap", "url", "setDynamicText", "layoutText", "text", "textPaint", "setHidden", "value", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
public final class SVGADynamicEntity {
    @NotNull
    private HashMap<String, BoringLayout> dynamicBoringLayoutText = new HashMap();
    @NotNull
    private HashMap<String, Function2<Canvas, Integer, Boolean>> dynamicDrawer = new HashMap();
    @NotNull
    private HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> dynamicDrawerSized = new HashMap();
    @NotNull
    private HashMap<String, Boolean> dynamicHidden = new HashMap();
    @NotNull
    private HashMap<String, IClickAreaListener> dynamicIClickArea = new HashMap();
    @NotNull
    private HashMap<String, Bitmap> dynamicImage = new HashMap();
    @NotNull
    private HashMap<String, StaticLayout> dynamicStaticLayoutText = new HashMap();
    @NotNull
    private HashMap<String, String> dynamicText = new HashMap();
    @NotNull
    private HashMap<String, TextPaint> dynamicTextPaint = new HashMap();
    private boolean isTextDirty;
    @NotNull
    private HashMap<String, int[]> mClickMap = new HashMap();

    @NotNull
    public final HashMap<String, Boolean> getDynamicHidden$TomatoLiveLibrary_zmRelease() {
        return this.dynamicHidden;
    }

    public final void setDynamicHidden$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Boolean> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicHidden = hashMap;
    }

    @NotNull
    public final HashMap<String, Bitmap> getDynamicImage$TomatoLiveLibrary_zmRelease() {
        return this.dynamicImage;
    }

    public final void setDynamicImage$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Bitmap> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicImage = hashMap;
    }

    @NotNull
    public final HashMap<String, String> getDynamicText$TomatoLiveLibrary_zmRelease() {
        return this.dynamicText;
    }

    public final void setDynamicText$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, String> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicText = hashMap;
    }

    @NotNull
    public final HashMap<String, TextPaint> getDynamicTextPaint$TomatoLiveLibrary_zmRelease() {
        return this.dynamicTextPaint;
    }

    public final void setDynamicTextPaint$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, TextPaint> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicTextPaint = hashMap;
    }

    @NotNull
    public final HashMap<String, StaticLayout> getDynamicStaticLayoutText$TomatoLiveLibrary_zmRelease() {
        return this.dynamicStaticLayoutText;
    }

    public final void setDynamicStaticLayoutText$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, StaticLayout> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicStaticLayoutText = hashMap;
    }

    @NotNull
    public final HashMap<String, BoringLayout> getDynamicBoringLayoutText$TomatoLiveLibrary_zmRelease() {
        return this.dynamicBoringLayoutText;
    }

    public final void setDynamicBoringLayoutText$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, BoringLayout> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicBoringLayoutText = hashMap;
    }

    @NotNull
    public final HashMap<String, Function2<Canvas, Integer, Boolean>> getDynamicDrawer$TomatoLiveLibrary_zmRelease() {
        return this.dynamicDrawer;
    }

    public final void setDynamicDrawer$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Function2<Canvas, Integer, Boolean>> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicDrawer = hashMap;
    }

    @NotNull
    public final HashMap<String, int[]> getMClickMap$TomatoLiveLibrary_zmRelease() {
        return this.mClickMap;
    }

    public final void setMClickMap$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, int[]> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.mClickMap = hashMap;
    }

    @NotNull
    public final HashMap<String, IClickAreaListener> getDynamicIClickArea$TomatoLiveLibrary_zmRelease() {
        return this.dynamicIClickArea;
    }

    public final void setDynamicIClickArea$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, IClickAreaListener> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicIClickArea = hashMap;
    }

    @NotNull
    public final HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> getDynamicDrawerSized$TomatoLiveLibrary_zmRelease() {
        return this.dynamicDrawerSized;
    }

    public final void setDynamicDrawerSized$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.dynamicDrawerSized = hashMap;
    }

    public final boolean isTextDirty$TomatoLiveLibrary_zmRelease() {
        return this.isTextDirty;
    }

    public final void setTextDirty$TomatoLiveLibrary_zmRelease(boolean z) {
        this.isTextDirty = z;
    }

    public final void setHidden(boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.dynamicHidden.put(str, Boolean.valueOf(z));
    }

    public final void setDynamicImage(@NotNull Bitmap bitmap, @NotNull String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.dynamicImage.put(str, bitmap);
    }

    public final void setDynamicImage(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str2, "forKey");
        SVGAParser.Companion.getThreadPoolExecutor$TomatoLiveLibrary_zmRelease().execute(new SVGADynamicEntity$setDynamicImage$1(this, str, new Handler(), str2));
    }

    public final void setDynamicText(@NotNull String str, @NotNull TextPaint textPaint, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(str2, "forKey");
        this.isTextDirty = true;
        this.dynamicText.put(str2, str);
        this.dynamicTextPaint.put(str2, textPaint);
    }

    public final void setDynamicText(@NotNull StaticLayout staticLayout, @NotNull String str) {
        Intrinsics.checkNotNullParameter(staticLayout, "layoutText");
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.isTextDirty = true;
        this.dynamicStaticLayoutText.put(str, staticLayout);
    }

    public final void setDynamicText(@NotNull BoringLayout boringLayout, @NotNull String str) {
        Intrinsics.checkNotNullParameter(boringLayout, "layoutText");
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.isTextDirty = true;
        if (BoringLayout.isBoring(boringLayout.getText(), boringLayout.getPaint()) != null) {
            boringLayout = (BoringLayout) this.dynamicBoringLayoutText.put(str, boringLayout);
        }
    }

    public final void setDynamicDrawer(@NotNull Function2<? super Canvas, ? super Integer, Boolean> function2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(function2, "drawer");
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.dynamicDrawer.put(str, function2);
    }

    public final void setClickArea(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "clickKey");
        for (String put : list) {
            this.dynamicIClickArea.put(put, new SVGADynamicEntity$setClickArea$1(this));
        }
    }

    public final void setClickArea(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "clickKey");
        this.dynamicIClickArea.put(str, new SVGADynamicEntity$setClickArea$2(this));
    }

    public final void setDynamicDrawerSized(@NotNull Function4<? super Canvas, ? super Integer, ? super Integer, ? super Integer, Boolean> function4, @NotNull String str) {
        Intrinsics.checkNotNullParameter(function4, "drawer");
        Intrinsics.checkNotNullParameter(str, "forKey");
        this.dynamicDrawerSized.put(str, function4);
    }

    public final void clearDynamicObjects() {
        this.isTextDirty = true;
        this.dynamicHidden.clear();
        this.dynamicImage.clear();
        this.dynamicText.clear();
        this.dynamicTextPaint.clear();
        this.dynamicStaticLayoutText.clear();
        this.dynamicBoringLayoutText.clear();
        this.dynamicDrawer.clear();
        this.dynamicIClickArea.clear();
        this.mClickMap.clear();
        this.dynamicDrawerSized.clear();
    }
}
