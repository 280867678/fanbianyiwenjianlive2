package com.danikula.videocache.sourcestorage;

import android.content.Context;
import com.danikula.videocache.server.SourceInfo;
import java.util.List;

/* loaded from: classes7.dex */
public interface SourceInfoStorage {
    SourceInfo get(String str);

    List<SourceInfo> getAll();

    Context getContext();

    void put(String str, SourceInfo sourceInfo);

    void release();
}
