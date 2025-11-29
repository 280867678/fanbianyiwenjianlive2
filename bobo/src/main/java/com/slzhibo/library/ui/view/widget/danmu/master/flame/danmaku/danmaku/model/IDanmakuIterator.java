package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

public interface IDanmakuIterator {
    boolean hasNext();

    BaseDanmaku next();

    void remove();

    void reset();
}
