package com.slzhibo.library.utils;

import android.app.Application;
import android.os.Parcelable;
import android.text.TextUtils;
import com.blankj.utilcode.util.CacheDiskUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.analytics.CustomProperties;
import com.slzhibo.library.analytics.GetAnalyticsDataListener;
import com.slzhibo.library.analytics.SAConfigOptions;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.util.JSONUtils;
import com.slzhibo.library.analytics.util.NetworkUtils;
import com.slzhibo.library.http.EventConfigRetrofit;
import com.slzhibo.library.http.EventReportRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LogEventConfigCacheEntity;
import com.slzhibo.library.model.LogEventConfigEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

public class SensorsDataAPIUtils {
    public static String TAG = "SensorsData";
    private static AtomicInteger errorCount = new AtomicInteger(0);

    private SensorsDataAPIUtils() {
    }

    public static void initSensorsDataAPI(final Application application) {
        if (application != null && AppUtils.isEnableLogEventReport() && AppUtils.isEventStatisticsService()) {
            SAConfigOptions sAConfigOptions = new SAConfigOptions();
            sAConfigOptions.setAutoTrackEventType(11).enableTrackAppCrash();
            SensorsDataAPI.startWithConfigOptions(application, sAConfigOptions);
            SensorsDataAPI.sharedInstance().trackFragmentAppViewScreen();
            initLogEventConfig();
            LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) CacheDiskUtils.getInstance().getParcelable(ConstantUtils.LOG_EVENT_KEY, LogEventConfigCacheEntity.CREATOR);
            if (logEventConfigCacheEntity != null) {
                setLogMinFlushInterval(logEventConfigCacheEntity.getEventList());
            }
            SensorsDataAPI.sharedInstance().setCustomExtraProperties(new CustomProperties() {
                public String getRuleString() {
                    return "com.slzhibo.library";
                }

                public JSONObject getAppPublicProperties(String str) {
                    JSONObject jSONObject = new JSONObject();
                    String networkType = NetworkUtils.networkType(application);
                    try {
                        Object obj = "1";
                        String str2 = "0";
                        jSONObject.put(AopConstants.WIFI, "WIFI".equals(networkType) ? obj : str2);
                        jSONObject.put(AopConstants.NETWORK_TYPE, networkType);
                        jSONObject.put(LogConstants.OPEN_ID, UserInfoManager.getInstance().getAppOpenId());
                        jSONObject.put(AopConstants.TIME_KEY, String.valueOf(System.currentTimeMillis()));
                        jSONObject.put(AopConstants.IS_FIRST_DAY, String.valueOf(SASystemUtils.isFirstDay()));
                        networkType = "isFirstTime";
                        if (TextUtils.equals(str, LogConstants.APP_INSTALL_EVENT_NAME) == null) {
                            obj = str2;
                        }
                        jSONObject.put(networkType, obj);
                    } catch (String str3) {
                        str3.printStackTrace();
                    }
                    return jSONObject;
                }

                public void dealRawProperties(String str, JSONObject jSONObject) {
                    String str2;
                    int hashCode = str.hashCode();
                    if (hashCode != 401582162) {
                        if (hashCode != 1221389025) {
                            if (hashCode == 1967735578) {
                                if (str.equals(AopConstants.APP_END_EVENT_NAME) != null) {
                                    str = true;
                                    str2 = AopConstants.SCREEN_NAME;
                                    if (str != null || str == 1) {
                                        jSONObject.remove(str2);
                                        jSONObject.remove("title");
                                    } else if (str == 2) {
                                        jSONObject.remove(str2);
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        } else if (str.equals(AopConstants.APP_START_EVENT_NAME) != null) {
                            str = null;
                            str2 = AopConstants.SCREEN_NAME;
                            if (str != null) {
                            }
                            jSONObject.remove(str2);
                            jSONObject.remove("title");
                        }
                    } else if (str.equals(AopConstants.APP_VIEW_SCREEN_EVENT_NAME) != null) {
                        str = 2;
                        str2 = AopConstants.SCREEN_NAME;
                        if (str != null) {
                        }
                        jSONObject.remove(str2);
                        jSONObject.remove("title");
                    }
                    str = -1;
                    str2 = AopConstants.SCREEN_NAME;
                    if (str != null) {
                    }
                    jSONObject.remove(str2);
                    jSONObject.remove("title");
                }
            });
            SensorsDataAPI.sharedInstance().setAnalyticsDataListener(new GetAnalyticsDataListener() {
                public void getAnalyticsDataList(List<JSONObject> list) {
                    String str = SensorsDataAPIUtils.TAG;
                    Object[] objArr = new Object[1];
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("rawList = ");
                    stringBuilder.append(list);
                    int i = 0;
                    objArr[0] = stringBuilder.toString();
                    LogUtils.iTag(str, objArr);
                    LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) CacheDiskUtils.getInstance().getParcelable(ConstantUtils.LOG_EVENT_KEY, LogEventConfigCacheEntity.CREATOR);
                    if (logEventConfigCacheEntity == null) {
                        LogUtils.iTag(SensorsDataAPIUtils.TAG, new Object[]{"没有上报配置，就都不上报"});
                        SensorsDataAPIUtils.deleteRedundantData(list);
                        return;
                    }
                    List eventList = logEventConfigCacheEntity.getEventList();
                    while (i < eventList.size()) {
                        LogEventConfigEntity logEventConfigEntity = (LogEventConfigEntity) eventList.get(i);
                        Object arrayList = new ArrayList();
                        String events = logEventConfigEntity.getEvents();
                        int timeLimit = logEventConfigEntity.getTimeLimit();
                        int quantityLimit = logEventConfigEntity.getQuantityLimit();
                        if (quantityLimit <= 0) {
                            quantityLimit = 100;
                        }
                        String id = logEventConfigEntity.getId();
                        List asList = Arrays.asList(events.split(","));
                        for (JSONObject jSONObject : list) {
                            if (asList.contains(jSONObject.optString(AopConstants.APP_EVENT_KEY))) {
                                arrayList.add(jSONObject);
                            }
                        }
                        if (arrayList.size() != 0) {
                            list.removeAll(arrayList);
                            SensorsDataAPIUtils.assertUploadData(arrayList, timeLimit, quantityLimit, id, application);
                        }
                        i++;
                    }
                    SensorsDataAPIUtils.deleteRedundantData(list);
                }
            });
        }
    }

    private static void deleteRedundantData(List<JSONObject> list) {
        if (list.size() > 0) {
            List arrayList = new ArrayList();
            for (JSONObject jSONObject : list) {
                arrayList.add((String) jSONObject.remove(AopConstants.DB_ID_KEY));
                String str = TAG;
                Object[] objArr = new Object[1];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("删除不在配置内的数据：");
                stringBuilder.append(jSONObject.optString(AopConstants.APP_EVENT_KEY));
                objArr[0] = stringBuilder.toString();
                LogUtils.iTag(str, objArr);
            }
            DbAdapter.getInstance().cleanupEvents(arrayList);
        }
    }

    public static void initLogEventConfig() {
        if (AppUtils.isEventStatisticsService()) {
            EventConfigRetrofit.getInstance().getApiService().getLogEventConfigService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LogEventConfigEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction<List<LogEventConfigEntity>>() {
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<List<LogEventConfigEntity>>(false) {
                public void accept(List<LogEventConfigEntity> list) {
                    LogUtils.json(SensorsDataAPIUtils.TAG, list);
                    LogEventUtils.eventName = SensorsDataAPIUtils.getEventNames(list);
                    Parcelable logEventConfigCacheEntity = new LogEventConfigCacheEntity();
                    logEventConfigCacheEntity.setEventList(list);
                    CacheDiskUtils.getInstance().put(ConstantUtils.LOG_EVENT_KEY, logEventConfigCacheEntity);
                    SensorsDataAPIUtils.setLogMinFlushInterval(list);
                    SensorsDataAPIUtils.initErrorReportData();
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    LogUtils.iTag(SensorsDataAPIUtils.TAG, new Object[]{th.getMessage()});
                    SensorsDataAPIUtils.initErrorReportData();
                }
            });
        }
    }

    private static List<String> getEventNames(List<LogEventConfigEntity> list) {
        List<String> arrayList = new ArrayList();
        for (LogEventConfigEntity events : list) {
            arrayList.addAll(Arrays.asList(events.getEvents().split(",")));
        }
        return arrayList;
    }

    private static void initErrorReportData() {
        uploadAppInstall();
        LiveDataEntity liveData = DBUtils.getLiveData();
        if (liveData != null) {
            LogEventUtils.uploadLeaveRoom(liveData);
            DBUtils.deleteAll(LiveDataEntity.class);
        }
        AnchorLiveDataEntity anchorLiveData = DBUtils.getAnchorLiveData();
        if (anchorLiveData != null) {
            LogEventUtils.uploadEndLive(anchorLiveData);
            DBUtils.deleteAll(AnchorLiveDataEntity.class);
        }
    }

    private static void uploadAppInstall() {
        SPUtils instance = SPUtils.getInstance();
        String str = LogConstants.IS_APP_INSTALL;
        boolean z = instance.getBoolean(str, true);
        if (AppUtils.isEnableLogEventReport() && z) {
            LogEventUtils.uploadAppInstall();
            SPUtils.getInstance().put(str, false);
        }
    }

    private static void setLogMinFlushInterval(List<LogEventConfigEntity> list) {
        if (list != null) {
            int i = 0;
            for (LogEventConfigEntity timeLimit : list) {
                int timeLimit2 = timeLimit.getTimeLimit();
                if (i == 0) {
                    i = timeLimit2;
                }
                i = Math.min(i, timeLimit2);
            }
            if (i > 0) {
                SensorsDataAPI.sharedInstance().setFlushInterval(i * 1000);
            }
        }
    }

    private static void assertUploadData(List<JSONObject> list, int i, int i2, String str, Application application) {
        String str2 = ConstantUtils.UPLOAD_TIME_KEY;
        long j = SPUtils.getInstance(str2).getLong(str);
        if (list.size() >= i2 || System.currentTimeMillis() - j >= ((long) (i * 1000))) {
            uploadLogEvent(list, application);
            SPUtils.getInstance(str2).put(str, System.currentTimeMillis());
        }
    }

    private static void uploadLogEvent(List<JSONObject> list, Application application) {
        final List arrayList = new ArrayList();
        for (JSONObject remove : list) {
            arrayList.add((String) remove.remove(AopConstants.DB_ID_KEY));
        }
        Map deviceInfo = SASystemUtils.getDeviceInfo(application);
        JSONObject remove2 = new JSONObject();
        try {
            remove2.put("device", new JSONObject(deviceInfo));
            remove2.put("events", new JSONArray(list));
            remove2.put(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId());
            remove2.put(LogConstants.APP_VERSION, SASystemUtils.getAppVersionName(application));
            remove2.put("lib", application.getString(R.string.fq_live_lib));
            remove2.put("libVersion", SASystemUtils.getLibVersion());
        } catch (List<JSONObject> list2) {
            list2.printStackTrace();
        }
        LogUtils.json(TAG, JSONUtils.formatJson(remove2.toString()));
        Map map = (Map) GsonUtils.fromJson(remove2.toString(), Map.class);
        if (AppUtils.isEventStatisticsService() != null) {
            EventReportRetrofit.getInstance().getApiService().uploadLogEventService(map).map(new ServerResultFunction<Object>() {
            }).onErrorResumeNext(new HttpResultFunction<LogEventConfigEntity>() {
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Object>(false) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    LogUtils.iTag(SensorsDataAPIUtils.TAG, new Object[]{"数据统计开始上报："});
                }

                public void accept(Object obj) {
                    obj = SensorsDataAPIUtils.TAG;
                    Object[] objArr = new Object[1];
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("数据统计上报成功：");
                    stringBuilder.append(arrayList);
                    objArr[0] = stringBuilder.toString();
                    LogUtils.iTag(obj, objArr);
                    SensorsDataAPIUtils.errorCount.set(0);
                    DbAdapter.getInstance().cleanupEvents(arrayList);
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    LogUtils.iTag(SensorsDataAPIUtils.TAG, new Object[]{"数据统计上报失败"});
                    SensorsDataAPIUtils.errorCount.incrementAndGet();
                    if (SensorsDataAPIUtils.errorCount.get() >= 3) {
                        SensorsDataAPI.sharedInstance().deleteAll();
                    }
                }
            });
        }
    }
}
