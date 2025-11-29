package com.taobao.gcanvas;

public class GCanvas {
    public static final ViewMode DEFAULT_VIEW_MODE = ViewMode.HYBRID_MODE;

    public enum ViewMode {
        NONE_MODE,
        SINGLE_CANVAS_MODE,
        SWITCH_MODE,
        HYBRID_MODE,
        FLOAT_HYBRID_MODE,
        WEEX_MODE
    }
}
