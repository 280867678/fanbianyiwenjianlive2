package com.google.android.gms.tagmanager;

import android.content.Context;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.zzbg;
import com.google.android.gms.internal.zzbh;
import com.google.android.gms.internal.zzbs;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class zzgl extends zzgi {
    private static final String ID = zzbg.UNIVERSAL_ANALYTICS.toString();
    private static final String zzkku = zzbh.ACCOUNT.toString();
    private static final String zzkkv = zzbh.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzkkw = zzbh.ENABLE_ECOMMERCE.toString();
    private static final String zzkkx = zzbh.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzkky = zzbh.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzkkz = zzbh.ANALYTICS_FIELDS.toString();
    private static final String zzkla = zzbh.TRACK_TRANSACTION.toString();
    private static final String zzklb = zzbh.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzklc = zzbh.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List<String> zzkld = Arrays.asList(ProductAction.ACTION_DETAIL, ProductAction.ACTION_CHECKOUT, ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, ProductAction.ACTION_PURCHASE, ProductAction.ACTION_REFUND);
    private static final Pattern zzkle = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzklf = Pattern.compile("metric(\\d+)");
    private static Map<String, String> zzklg;
    private static Map<String, String> zzklh;
    private final DataLayer zzkde;
    private final Set<String> zzkli;
    private final zzgg zzklj;

    public zzgl(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new zzgg(context));
    }

    private zzgl(Context context, DataLayer dataLayer, zzgg zzgg) {
        super(ID, new String[0]);
        this.zzkde = dataLayer;
        this.zzklj = zzgg;
        this.zzkli = new HashSet();
        this.zzkli.add("");
        this.zzkli.add("0");
        this.zzkli.add("false");
    }

    private final void zza(Tracker tracker, Map<String, zzbs> map) {
        Map<String, String> map2;
        Map<String, String> map3;
        String zzme = zzme("transactionId");
        if (zzme == null) {
            zzdj.e("Cannot find transactionId in data layer.");
            return;
        }
        LinkedList<Map<String, String>> linkedList = new LinkedList();
        try {
            Map<String, String> zzi = zzi(map.get(zzkkz));
            zzi.put("&t", "transaction");
            zzbs zzbs = map.get(zzklb);
            if (zzbs != null) {
                map2 = zzh(zzbs);
            } else {
                if (zzklg == null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("transactionId", "&ti");
                    hashMap.put("transactionAffiliation", "&ta");
                    hashMap.put("transactionTax", "&tt");
                    hashMap.put("transactionShipping", "&ts");
                    hashMap.put("transactionTotal", "&tr");
                    hashMap.put("transactionCurrency", "&cu");
                    zzklg = hashMap;
                }
                map2 = zzklg;
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                zzd(zzi, entry.getValue(), zzme(entry.getKey()));
            }
            linkedList.add(zzi);
            List<Map<String, String>> zzmf = zzmf("transactionProducts");
            if (zzmf != null) {
                for (Map<String, String> map4 : zzmf) {
                    if (map4.get("name") == null) {
                        zzdj.e("Unable to send transaction item hit due to missing 'name' field.");
                        return;
                    }
                    Map<String, String> zzi2 = zzi(map.get(zzkkz));
                    zzi2.put("&t", "item");
                    zzi2.put("&ti", zzme);
                    zzbs zzbs2 = map.get(zzklc);
                    if (zzbs2 != null) {
                        map3 = zzh(zzbs2);
                    } else {
                        if (zzklh == null) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("name", "&in");
                            hashMap2.put("sku", "&ic");
                            hashMap2.put("category", "&iv");
                            hashMap2.put("price", "&ip");
                            hashMap2.put("quantity", "&iq");
                            hashMap2.put("currency", "&cu");
                            zzklh = hashMap2;
                        }
                        map3 = zzklh;
                    }
                    for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                        zzd(zzi2, entry2.getValue(), map4.get(entry2.getKey()));
                    }
                    linkedList.add(zzi2);
                }
            }
            for (Map<String, String> map5 : linkedList) {
                tracker.send(map5);
            }
        } catch (IllegalArgumentException e) {
            zzdj.zzb("Unable to send transaction", e);
        }
    }

    private static Product zzaa(Map<String, Object> map) {
        String str;
        String valueOf;
        String str2;
        Product product = new Product();
        Object obj = map.get("id");
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get(ViewProps.POSITION);
        if (obj7 != null) {
            product.setPosition(zzar(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzaq(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zzar(obj9).intValue());
        }
        for (String str3 : map.keySet()) {
            Matcher matcher = zzkle.matcher(str3);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str3)));
                } catch (NumberFormatException unused) {
                    str = "illegal number in custom dimension value: ";
                    valueOf = String.valueOf(str3);
                    if (valueOf.length() == 0) {
                        str2 = new String(str);
                        zzdj.zzcu(str2);
                    }
                    str2 = str.concat(valueOf);
                    zzdj.zzcu(str2);
                }
            } else {
                Matcher matcher2 = zzklf.matcher(str3);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzar(map.get(str3)).intValue());
                    } catch (NumberFormatException unused2) {
                        str = "illegal number in custom metric value: ";
                        valueOf = String.valueOf(str3);
                        if (valueOf.length() == 0) {
                            str2 = new String(str);
                            zzdj.zzcu(str2);
                        }
                        str2 = str.concat(valueOf);
                        zzdj.zzcu(str2);
                    }
                }
            }
        }
        return product;
    }

    private static Double zzaq(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf) : new String("Cannot convert the object to Double: "));
            }
        } else if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        } else {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            String valueOf2 = String.valueOf(obj.toString());
            throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf2) : new String("Cannot convert the object to Double: "));
        }
    }

    private static Integer zzar(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf) : new String("Cannot convert the object to Integer: "));
            }
        } else if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        } else {
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            String valueOf2 = String.valueOf(obj.toString());
            throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf2) : new String("Cannot convert the object to Integer: "));
        }
    }

    private static void zzd(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private static Map<String, String> zzh(zzbs zzbs) {
        Object zzg = zzgk.zzg(zzbs);
        if (!(zzg instanceof Map)) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) zzg).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private static boolean zzh(Map<String, zzbs> map, String str) {
        zzbs zzbs = map.get(str);
        if (zzbs == null) {
            return false;
        }
        return zzgk.zzf(zzbs).booleanValue();
    }

    private final Map<String, String> zzi(zzbs zzbs) {
        if (zzbs == null) {
            return new HashMap();
        }
        Map<String, String> zzh = zzh(zzbs);
        if (zzh == null) {
            return new HashMap();
        }
        String str = zzh.get("&aip");
        if (str != null && this.zzkli.contains(str.toLowerCase())) {
            zzh.remove("&aip");
        }
        return zzh;
    }

    private final String zzme(String str) {
        Object obj = this.zzkde.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private final List<Map<String, String>> zzmf(String str) {
        Object obj = this.zzkde.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List<Map<String, String>> list = (List) obj;
            for (Map<String, String> map : list) {
                if (!(map instanceof Map)) {
                    throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
                }
            }
            return list;
        }
        throw new IllegalArgumentException("transactionProducts should be of type List.");
    }

    @Override // com.google.android.gms.tagmanager.zzgi, com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ boolean zzbdp() {
        return super.zzbdp();
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ String zzbew() {
        return super.zzbew();
    }

    @Override // com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ Set zzbex() {
        return super.zzbex();
    }

    @Override // com.google.android.gms.tagmanager.zzgi, com.google.android.gms.tagmanager.zzbr
    public final /* bridge */ /* synthetic */ zzbs zzv(Map map) {
        return super.zzv(map);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0042, code lost:
        if ((r13 instanceof java.util.Map) != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0053, code lost:
        if ((r13 instanceof java.util.Map) != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        r13 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0178  */
    @Override // com.google.android.gms.tagmanager.zzgi
    public final void zzx(Map<String, zzbs> map) {
        boolean z;
        ProductAction productAction;
        Object obj;
        Tracker zzlz = this.zzklj.zzlz("_GTM_DEFAULT_TRACKER_");
        zzlz.enableAdvertisingIdCollection(zzh(map, "collect_adid"));
        if (zzh(map, zzkkw)) {
            HitBuilders.ScreenViewBuilder screenViewBuilder = new HitBuilders.ScreenViewBuilder();
            Map<String, String> zzi = zzi(map.get(zzkkz));
            screenViewBuilder.setAll(zzi);
            List<Map> list = null;
            Object zzg = zzh(map, zzkkx) ? this.zzkde.get("ecommerce") : zzgk.zzg(map.get(zzkky));
            Map map2 = (Map) zzg;
            if (map2 != null) {
                String str = zzi.get("&cu");
                if (str == null) {
                    str = (String) map2.get("currencyCode");
                }
                if (str != null) {
                    screenViewBuilder.set("&cu", str);
                }
                Object obj2 = map2.get("impressions");
                if (obj2 instanceof List) {
                    for (Map map3 : (List) obj2) {
                        try {
                            screenViewBuilder.addImpression(zzaa(map3), (String) map3.get("list"));
                        } catch (RuntimeException e) {
                            String valueOf = String.valueOf(e.getMessage());
                            zzdj.e(valueOf.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(valueOf) : new String("Failed to extract a product from DataLayer. "));
                        }
                    }
                }
                if (map2.containsKey("promoClick")) {
                    obj = map2.get("promoClick");
                } else {
                    if (map2.containsKey("promoView")) {
                        obj = map2.get("promoView");
                    }
                    z = true;
                    if (list != null) {
                        for (Map map4 : list) {
                            try {
                                Promotion promotion = new Promotion();
                                String str2 = (String) map4.get("id");
                                if (str2 != null) {
                                    promotion.setId(String.valueOf(str2));
                                }
                                String str3 = (String) map4.get("name");
                                if (str3 != null) {
                                    promotion.setName(String.valueOf(str3));
                                }
                                String str4 = (String) map4.get("creative");
                                if (str4 != null) {
                                    promotion.setCreative(String.valueOf(str4));
                                }
                                String str5 = (String) map4.get(ViewProps.POSITION);
                                if (str5 != null) {
                                    promotion.setPosition(String.valueOf(str5));
                                }
                                screenViewBuilder.addPromotion(promotion);
                            } catch (RuntimeException e2) {
                                String valueOf2 = String.valueOf(e2.getMessage());
                                zzdj.e(valueOf2.length() != 0 ? "Failed to extract a promotion from DataLayer. ".concat(valueOf2) : new String("Failed to extract a promotion from DataLayer. "));
                            }
                        }
                        if (map2.containsKey("promoClick")) {
                            screenViewBuilder.set("&promoa", "click");
                            z = false;
                        } else {
                            screenViewBuilder.set("&promoa", Promotion.ACTION_VIEW);
                        }
                    }
                    if (z) {
                        Iterator<String> it2 = zzkld.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            String next = it2.next();
                            if (map2.containsKey(next)) {
                                Map map5 = (Map) map2.get(next);
                                List<Map> list2 = (List) map5.get("products");
                                if (list2 != null) {
                                    for (Map map6 : list2) {
                                        try {
                                            screenViewBuilder.addProduct(zzaa(map6));
                                        } catch (RuntimeException e3) {
                                            String valueOf3 = String.valueOf(e3.getMessage());
                                            zzdj.e(valueOf3.length() != 0 ? "Failed to extract a product from DataLayer. ".concat(valueOf3) : new String("Failed to extract a product from DataLayer. "));
                                        }
                                    }
                                }
                                try {
                                    if (map5.containsKey("actionField")) {
                                        Map map7 = (Map) map5.get("actionField");
                                        productAction = new ProductAction(next);
                                        Object obj3 = map7.get("id");
                                        if (obj3 != null) {
                                            productAction.setTransactionId(String.valueOf(obj3));
                                        }
                                        Object obj4 = map7.get("affiliation");
                                        if (obj4 != null) {
                                            productAction.setTransactionAffiliation(String.valueOf(obj4));
                                        }
                                        Object obj5 = map7.get("coupon");
                                        if (obj5 != null) {
                                            productAction.setTransactionCouponCode(String.valueOf(obj5));
                                        }
                                        Object obj6 = map7.get("list");
                                        if (obj6 != null) {
                                            productAction.setProductActionList(String.valueOf(obj6));
                                        }
                                        Object obj7 = map7.get("option");
                                        if (obj7 != null) {
                                            productAction.setCheckoutOptions(String.valueOf(obj7));
                                        }
                                        Object obj8 = map7.get("revenue");
                                        if (obj8 != null) {
                                            productAction.setTransactionRevenue(zzaq(obj8).doubleValue());
                                        }
                                        Object obj9 = map7.get("tax");
                                        if (obj9 != null) {
                                            productAction.setTransactionTax(zzaq(obj9).doubleValue());
                                        }
                                        Object obj10 = map7.get("shipping");
                                        if (obj10 != null) {
                                            productAction.setTransactionShipping(zzaq(obj10).doubleValue());
                                        }
                                        Object obj11 = map7.get("step");
                                        if (obj11 != null) {
                                            productAction.setCheckoutStep(zzar(obj11).intValue());
                                        }
                                    } else {
                                        productAction = new ProductAction(next);
                                    }
                                    screenViewBuilder.setProductAction(productAction);
                                } catch (RuntimeException e4) {
                                    String valueOf4 = String.valueOf(e4.getMessage());
                                    zzdj.e(valueOf4.length() != 0 ? "Failed to extract a product action from DataLayer. ".concat(valueOf4) : new String("Failed to extract a product action from DataLayer. "));
                                }
                            }
                        }
                    }
                }
                list = (List) ((Map) obj).get("promotions");
                z = true;
                if (list != null) {
                }
                if (z) {
                }
            }
            zzlz.send(screenViewBuilder.build());
        } else if (zzh(map, zzkkv)) {
            zzlz.send(zzi(map.get(zzkkz)));
        } else if (zzh(map, zzkla)) {
            zza(zzlz, map);
        } else {
            zzdj.zzcu("Ignoring unknown tag.");
        }
    }
}
