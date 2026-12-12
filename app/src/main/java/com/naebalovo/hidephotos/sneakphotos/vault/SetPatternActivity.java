package com.naebalovo.hidephotos.sneakphotos.vault;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.andrognito.patternlockview.PatternLockView;
import com.andrognito.patternlockview.listener.*;
import com.andrognito.patternlockview.utils.*;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class SetPatternActivity extends AppCompatActivity {
	
	private String orig_pattern = "";
	private boolean isPatternSet = false;
	
	private LinearLayout linear1;
	private TextView textview1;
	private PatternLockView patternlockview1;
	private TextView textview5;
	
	private SharedPreferences shared_prefs;
	private Intent intent = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.set_pattern);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		textview1 = findViewById(R.id.textview1);
		patternlockview1 = findViewById(R.id.patternlockview1);
		textview5 = findViewById(R.id.textview5);
		shared_prefs = getSharedPreferences("data", Activity.MODE_PRIVATE);
		
		patternlockview1.addPatternLockListener(new PatternLockViewListener() {
			@Override
			public void onStarted() {
				
			}
			
			@Override
			public void onProgress(List<PatternLockView.Dot> _pattern) {
				
			}
			
			@Override
			public void onComplete(List<PatternLockView.Dot> _pattern) {
				if (!isPatternSet) {
					orig_pattern = PatternLockUtils.patternToString(patternlockview1, _pattern);
					isPatternSet = true;
					textview1.setText("Повторять пин-код");
					patternlockview1.clearPattern();
				}
				else {
					if (orig_pattern.equals(PatternLockUtils.patternToString(patternlockview1, _pattern))) {
						shared_prefs.edit().putString("pattern", PatternLockUtils.patternToString(patternlockview1, _pattern)).commit();
						SketchwareUtil.showMessage(getApplicationContext(), "сделанный!");
						intent.setClass(getApplicationContext(), HomeActivity.class);
						startActivity(intent);
					}
					else {
						SketchwareUtil.showMessage(getApplicationContext(), "неправильный!");
						patternlockview1.clearPattern();
					}
				}
			}
			
			@Override
			public void onCleared() {
				
			}
		});
		
		textview5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), UnlimitedActivity.class);
				startActivity(intent);
			}
		});
	}
	
	private void initializeLogic() {
		if (!shared_prefs.contains("pattern")) {
			intent.setClass(getApplicationContext(), DisclaimerActivity.class);
			startActivity(intent);
			textview5.setVisibility(View.GONE);
		}
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}