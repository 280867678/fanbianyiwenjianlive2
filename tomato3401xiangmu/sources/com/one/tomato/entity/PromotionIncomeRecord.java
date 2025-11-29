package com.one.tomato.entity;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class PromotionIncomeRecord {
    public String code;
    public int currentPage;
    public ArrayList<Record> data;
    public String description;
    public int pageSize;
    public boolean success;
    public int totalCount;
    public int totalPage;
    public String totalSettlement;

    /* loaded from: classes3.dex */
    public static class Record {
        public String date;
        public int level;
        public String telephone;
        public String totalSettlement;
    }
}
