package com.amazonaws.regions;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class RegionMetadata {

    /* renamed from: a */
    private final List<Region> f7741a;

    public RegionMetadata(List<Region> list) {
        if (list != null) {
            this.f7741a = Collections.unmodifiableList(new ArrayList(list));
            return;
        }
        throw new IllegalArgumentException("regions cannot be null");
    }

    /* renamed from: a */
    public List<Region> m64586a() {
        return this.f7741a;
    }

    /* renamed from: a */
    public Region m64585a(String str) {
        for (Region region : this.f7741a) {
            if (region.m64600a().equals(str)) {
                return region;
            }
        }
        return null;
    }

    /* renamed from: b */
    public List<Region> m64584b(String str) {
        LinkedList linkedList = new LinkedList();
        for (Region region : this.f7741a) {
            if (region.m64593c(str)) {
                linkedList.add(region);
            }
        }
        return linkedList;
    }

    /* renamed from: c */
    public Region m64583c(String str) {
        String d = m64582d(str);
        for (Region region : this.f7741a) {
            for (String str2 : region.m64594c().values()) {
                if (d.equals(m64582d(str2))) {
                    return region;
                }
            }
        }
        throw new IllegalArgumentException("No region found with any service for endpoint " + str);
    }

    /* renamed from: d */
    private static String m64582d(String str) {
        String host = URI.create(str).getHost();
        if (host != null) {
            return host;
        }
        return URI.create("http://" + str).getHost();
    }

    public String toString() {
        return this.f7741a.toString();
    }
}
