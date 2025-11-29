package com.seven.movie.pay.mvp.model.data;

import android.content.Context;
import android.util.ArrayMap;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.pay.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.cli.HelpFormatter;

public class AccountDataHelper {
    private static AccountDataHelper accountDataHelper;

    public static AccountDataHelper getInstance() {
        if (accountDataHelper == null) {
            accountDataHelper = new AccountDataHelper();
        }
        return accountDataHelper;
    }

    public int getMonthPosition(int i) {
        List sixMonthString = getSixMonthString();
        for (int i2 = 0; i2 < sixMonthString.size(); i2++) {
            if (((Integer) sixMonthString.get(i2)).intValue() == i) {
                return i2;
            }
        }
        return 0;
    }

    public List<Integer> getSixMonthString() {
        List sixMonth = getSixMonth();
        List<Integer> arrayList = new ArrayList();
        for (int i = 0; i < sixMonth.size(); i++) {
            arrayList.add(Integer.valueOf(getStringToInteger(((String) sixMonth.get(i)).split(HelpFormatter.DEFAULT_OPT_PREFIX)[1])));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public Map<String, List<String>> getYearAndMonthSixMonth() {
        Map<String, List<String>> arrayMap = new ArrayMap();
        List sixMonth = getSixMonth();
        for (int i = 0; i < sixMonth.size(); i++) {
            String[] split = ((String) sixMonth.get(i)).split(HelpFormatter.DEFAULT_OPT_PREFIX);
            List arrayList;
            if (arrayMap.get(split[0]) == null) {
                arrayList = new ArrayList();
                arrayList.add(split[1]);
                arrayMap.put(split[0], arrayList);
            } else {
                arrayList = (List) arrayMap.get(split[0]);
                arrayList.add(split[1]);
                arrayMap.put(split[0], arrayList);
            }
        }
        return arrayMap;
    }

    private ArrayList<String> getSixMonth() {
        Calendar instance = Calendar.getInstance();
        instance.add(2, -4);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(instance.get(1));
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(instance.get(2));
        String stringBuilder2 = stringBuilder.toString();
        ArrayList<String> arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        Calendar instance2 = Calendar.getInstance();
        Calendar instance3 = Calendar.getInstance();
        try {
            instance2.setTime(simpleDateFormat.parse(stringBuilder2));
            instance2.set(instance2.get(1), instance2.get(2), 1);
            instance3.setTime(simpleDateFormat.parse(simpleDateFormat.format(new Date())));
            instance3.set(instance3.get(1), instance3.get(2), 2);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        while (instance2.before(instance3)) {
            arrayList.add(simpleDateFormat.format(instance2.getTime()));
            instance2.add(2, 1);
        }
        return arrayList;
    }

    private int getStringToInteger(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = this;
        r1 = java.lang.Integer.parseInt(r1);	 Catch:{ Exception -> 0x0005 }
        return r1;
    L_0x0005:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.pay.mvp.model.data.AccountDataHelper.getStringToInteger(java.lang.String):int");
    }

    public List<Buytimep> getTimeData() {
        Map yearAndMonthSixMonth = getYearAndMonthSixMonth();
        List<Buytimep> arrayList = new ArrayList();
        for (Entry entry : yearAndMonthSixMonth.entrySet()) {
            Buytimep buytimep = new Buytimep();
            buytimep.setYear((String) entry.getKey());
            buytimep.setMonths((List) entry.getValue());
            arrayList.add(buytimep);
        }
        return arrayList;
    }

    public List<TransactionTypep> getTransactionType(Context context, int i) {
        List<TransactionTypep> arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R.array.transaction_type_name);
        context = context.getResources().getIntArray(R.array.transaction_type);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            TransactionTypep transactionTypep = new TransactionTypep();
            transactionTypep.setIncomeType(Integer.valueOf(context[i2]));
            transactionTypep.setName(stringArray[i2]);
            if (i == i2) {
                transactionTypep.setSelect(true);
            }
            arrayList.add(transactionTypep);
        }
        return arrayList;
    }
}
