package com.gen.p172mh.webapps.modules;

import java.io.Serializable;
import java.util.LinkedHashMap;

/* renamed from: com.gen.mh.webapps.modules.StorageLinkedHashMap */
/* loaded from: classes4.dex */
public class StorageLinkedHashMap<K, V> extends LinkedHashMap<K, V> implements Serializable {
    public StorageLinkedHashMap(boolean z) {
        super(16, 0.75f, z);
    }
}
