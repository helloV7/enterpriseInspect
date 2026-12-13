package com.jyt.enterpriseinspect;

import android.app.Application;

import com.baidu.mapapi.SDKInitializer;
import com.orhanobut.hawk.Hawk;

/**
 * Created by v7 on 2016/12/22.
 */

public class App extends Application {

    public static final String baidu_ak = "YOUR_BAIDU_MAP_API_KEY";
    public static final int baidu_appId = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        SDKInitializer.initialize(getApplicationContext());

        Hawk.init(getApplicationContext()).build();
    }
}
