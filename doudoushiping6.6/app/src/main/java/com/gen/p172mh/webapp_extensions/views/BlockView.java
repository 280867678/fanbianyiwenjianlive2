package com.gen.p172mh.webapp_extensions.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.BlockView */
/* loaded from: classes4.dex */
public class BlockView extends NativeViewPlugin.NativeView {

    /* renamed from: a */
    ImageView f15909a;

    /* renamed from: b */
    private NativeViewPlugin.NativeView.MethodHandler f15910b = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.BlockView.4
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.m52065a(String.valueOf(list.get(0)));
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: c */
    private NativeViewPlugin.NativeView.MethodHandler f15911c = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.BlockView.5
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.m52061b(list.get(0).toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    /* renamed from: d */
    private NativeViewPlugin.NativeView.MethodHandler f15912d = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.BlockView.6
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() > 0 && list.get(0) != null && BlockView.this.f15909a != null) {
                BlockView.this.m52063a(((Boolean) list.get(0)).booleanValue());
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                methodCallback.run(hashMap);
            }
        }
    };

    /* renamed from: e */
    private NativeViewPlugin.NativeView.MethodHandler f15913e = new NativeViewPlugin.NativeView.MethodHandler() { // from class: com.gen.mh.webapp_extensions.views.BlockView.7
        @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView.MethodHandler
        public void run(List list, NativeViewPlugin.NativeView.MethodCallback methodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.m52059c((String) list.get(0));
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }
    };

    public BlockView(Context context) {
        super(context);
        registerMethod("setBackgroundColor", this.f15910b);
        registerMethod("setSrc", this.f15911c);
        registerMethod("setScaleType", this.f15913e);
        registerMethod("setTouchEnable", this.f15912d);
    }

    @Override // com.gen.p172mh.webapps.pugins.NativeViewPlugin.NativeView
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.f15909a = new ImageView(getContext());
        this.f15909a.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.f15909a);
        this.f15909a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setFixed(true);
        if (obj != null) {
            m52064a((Map) obj);
        }
    }

    /* renamed from: a */
    private void m52064a(Map map) {
        if (map.get(C6639b.f21525u) != null) {
            m52065a(map.get(C6639b.f21525u).toString());
        }
        if (map.get("src") != null) {
            m52061b(map.get("src").toString());
        }
        if (map.get("touchEnable") != null) {
            m52063a(Boolean.valueOf(map.get("touchEnable").toString()).booleanValue());
        }
        if (map.get("scaleType") != null) {
            m52059c(map.get("scaleType").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m52065a(final String str) {
        ImageView imageView = this.f15909a;
        if (imageView != null) {
            imageView.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.BlockView.1
                @Override // java.lang.Runnable
                public void run() {
                    BlockView.this.setBackgroundColor(Utils.colorFromCSS(str));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m52061b(final String str) {
        ImageView imageView = this.f15909a;
        if (imageView != null) {
            imageView.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.BlockView.2
                @Override // java.lang.Runnable
                public void run() {
                    SelectionSpec.getInstance().imageEngine.load(BlockView.this.f15909a.getContext(), BlockView.this.f15909a, Uri.parse(str));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public void m52063a(boolean z) {
        if (z) {
            setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.BlockView.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        hashMap3.put("x", Float.valueOf(motionEvent.getX()));
                        hashMap3.put("y", Float.valueOf(motionEvent.getY()));
                        hashMap4.put("x", Float.valueOf(motionEvent.getRawX()));
                        hashMap4.put("y", Float.valueOf(motionEvent.getRawY()));
                        hashMap2.put("local", hashMap3);
                        hashMap2.put("global", hashMap4);
                        hashMap.put("type", "click");
                        hashMap.put("value", hashMap2);
                        BlockView.this.sendEvent(hashMap, null);
                    }
                    return true;
                }
            });
        } else {
            setOnTouchListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m52059c(String str) {
        ImageView.ScaleType scaleType;
        if (this.f15909a != null) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 101393) {
                if (hashCode != 3143043) {
                    if (hashCode == 951526612 && str.equals("contain")) {
                        c = 2;
                    }
                } else if (str.equals("fill")) {
                    c = 1;
                }
            } else if (str.equals("fit")) {
                c = 0;
            }
            if (c == 0) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else if (c != 1) {
                scaleType = c != 2 ? null : ImageView.ScaleType.CENTER_CROP;
            } else {
                scaleType = ImageView.ScaleType.FIT_XY;
            }
            if (scaleType != null) {
                this.f15909a.setScaleType(scaleType);
            }
        }
    }
}
