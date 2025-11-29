package com.one.tomato.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PromotionTop50 {
    public String code;
    public int currentPage;
    public ArrayList<Record> data;
    public String description;
    public int pageSize;
    public boolean success;
    public int totalCount;
    public int totalPage;

    /* loaded from: classes3.dex */
    public static class Record implements Serializable {
        public String id;
        public String money;
        public String telephone;
    }
}
