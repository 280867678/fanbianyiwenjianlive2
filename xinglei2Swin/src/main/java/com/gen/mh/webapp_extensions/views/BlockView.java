package com.gen.mh.webapp_extensions.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.RelativeLayout.LayoutParams;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodCallback;
import com.gen.mh.webapps.pugins.NativeViewPlugin$NativeView$MethodHandler;
import com.gen.mh.webapps.pugins.NativeViewPlugin.NativeView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BlockView extends NativeView {
    ImageView imageView;
    private NativeViewPlugin$NativeView$MethodHandler setBackgroundColor = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.doBackgroundColor(String.valueOf(list.get(0)));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setScaleType = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.doScaleType((String) list.get(0));
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setSrc = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView.this.doSrc(list.get(0).toString());
            }
            list = new HashMap();
            list.put("success", Boolean.valueOf(true));
            nativeViewPlugin$NativeView$MethodCallback.run(list);
        }
    };
    private NativeViewPlugin$NativeView$MethodHandler setTouchEnable = new NativeViewPlugin$NativeView$MethodHandler() {
        public void run(List list, NativeViewPlugin$NativeView$MethodCallback nativeViewPlugin$NativeView$MethodCallback) {
            if (list.size() > 0 && list.get(0) != null) {
                BlockView blockView = BlockView.this;
                if (blockView.imageView != null) {
                    blockView.doTouchEnable(((Boolean) list.get(0)).booleanValue());
                    list = new HashMap();
                    list.put("success", Boolean.valueOf(true));
                    nativeViewPlugin$NativeView$MethodCallback.run(list);
                }
            }
        }
    };

    public BlockView(Context context) {
        super(context);
        registerMethod("setBackgroundColor", this.setBackgroundColor);
        registerMethod("setSrc", this.setSrc);
        registerMethod("setScaleType", this.setScaleType);
        registerMethod("setTouchEnable", this.setTouchEnable);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        this.imageView = new ImageView(getContext());
        this.imageView.setScaleType(ScaleType.FIT_CENTER);
        addView(this.imageView);
        this.imageView.setLayoutParams(new LayoutParams(-1, -1));
        setFixed(true);
        if (obj != null) {
            initParams((Map) obj);
        }
    }

    private void initParams(Map map) {
        String str = TtmlNode.ATTR_TTS_BACKGROUND_COLOR;
        if (map.get(str) != null) {
            doBackgroundColor(map.get(str).toString());
        }
        str = "src";
        if (map.get(str) != null) {
            doSrc(map.get(str).toString());
        }
        str = "touchEnable";
        if (map.get(str) != null) {
            doTouchEnable(Boolean.valueOf(map.get(str).toString()).booleanValue());
        }
        str = "scaleType";
        if (map.get(str) != null) {
            doScaleType(map.get(str).toString());
        }
    }

    private void doBackgroundColor(String str) {
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.post(new BlockView$1(this, str));
        }
    }

    private void doSrc(String str) {
        ImageView imageView = this.imageView;
        if (imageView != null) {
            imageView.post(new BlockView$2(this, str));
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void doTouchEnable(boolean z) {
        if (z) {
            setOnTouchListener(new BlockView$3(this));
        } else {
            setOnTouchListener(false);
        }
    }

    private void doScaleType(String str) {
        if (this.imageView != null) {
            int i = -1;
            int hashCode = str.hashCode();
            if (hashCode != 101393) {
                if (hashCode != 3143043) {
                    if (hashCode == 951526612) {
                        if (str.equals("contain") != null) {
                            i = 2;
                        }
                    }
                } else if (str.equals("fill") != null) {
                    i = 1;
                }
            } else if (str.equals("fit") != null) {
                i = 0;
            }
            if (i == 0) {
                str = ScaleType.CENTER_INSIDE;
            } else if (i == 1) {
                str = ScaleType.FIT_XY;
            } else if (i != 2) {
                str = null;
            } else {
                str = ScaleType.CENTER_CROP;
            }
            if (str != null) {
                this.imageView.setScaleType(str);
            }
        }
    }
}
