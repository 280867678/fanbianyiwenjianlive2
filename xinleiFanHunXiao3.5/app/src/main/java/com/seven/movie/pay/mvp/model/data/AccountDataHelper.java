package com.seven.movie.pay.mvp.model.data;

import android.content.Context;
import android.util.ArrayMap;
import com.seven.movie.commonservice.pay.bean.rep.Buytimep;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.pay.C5080R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.apache.commons.cli.HelpFormatter;

/* loaded from: classes2.dex */
public class AccountDataHelper {
    private static AccountDataHelper accountDataHelper;

    public static AccountDataHelper getInstance() {
        if (accountDataHelper == null) {
            accountDataHelper = new AccountDataHelper();
        }
        return accountDataHelper;
    }

    public int getMonthPosition(int i) {
        List<Integer> sixMonthString = getSixMonthString();
        for (int i2 = 0; i2 < sixMonthString.size(); i2++) {
            if (sixMonthString.get(i2).intValue() == i) {
                return i2;
            }
        }
        return 0;
    }

    public List<Integer> getSixMonthString() {
        ArrayList<String> sixMonth = getSixMonth();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sixMonth.size(); i++) {
            arrayList.add(Integer.valueOf(getStringToInteger(sixMonth.get(i).split(HelpFormatter.DEFAULT_OPT_PREFIX)[1])));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public Map<String, List<String>> getYearAndMonthSixMonth() {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList<String> sixMonth = getSixMonth();
        for (int i = 0; i < sixMonth.size(); i++) {
            String[] split = sixMonth.get(i).split(HelpFormatter.DEFAULT_OPT_PREFIX);
            if (arrayMap.get(split[0]) == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(split[1]);
                arrayMap.put(split[0], arrayList);
            } else {
                List list = (List) arrayMap.get(split[0]);
                list.add(split[1]);
                arrayMap.put(split[0], list);
            }
        }
        return arrayMap;
    }

    private ArrayList<String> getSixMonth() {
        Calendar instance;
        Calendar.getInstance().add(2, -4);
        String str = instance.get(1) + HelpFormatter.DEFAULT_OPT_PREFIX + instance.get(2);
        ArrayList<String> arrayList = new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        Calendar instance2 = Calendar.getInstance();
        Calendar instance3 = Calendar.getInstance();
        try {
            instance2.setTime(simpleDateFormat.parse(str));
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

    private int getStringToInteger(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public List<Buytimep> getTimeData() {
        Map<String, List<String>> yearAndMonthSixMonth = getYearAndMonthSixMonth();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : yearAndMonthSixMonth.entrySet()) {
            Buytimep buytimep = new Buytimep();
            buytimep.setYear(entry.getKey());
            buytimep.setMonths(entry.getValue());
            arrayList.add(buytimep);
        }
        return arrayList;
    }

    public List<TransactionTypep> getTransactionType(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C5080R.array.transaction_type_name);
        int[] intArray = context.getResources().getIntArray(C5080R.array.transaction_type);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            TransactionTypep transactionTypep = new TransactionTypep();
            transactionTypep.setIncomeType(Integer.valueOf(intArray[i2]));
            transactionTypep.setName(stringArray[i2]);
            if (i == i2) {
                transactionTypep.setSelect(true);
            }
            arrayList.add(transactionTypep);
        }
        return arrayList;
    }
}
