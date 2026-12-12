package com.naebalovo.hidephotos.sneakphotos.vault;

import android.animation.*;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.*;
import android.content.*;
import android.content.Context;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Vibrator;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class AdViewActivity extends AppCompatActivity {
	
	private double ad_id = 0;
	private String path = "";
	
	private LinearLayout linear1;
	private TextView textview1;
	private VideoView display;
	
	private ObjectAnimator obj_anim = new ObjectAnimator();
	private Vibrator vibrator;
	private Intent intent = new Intent();
	private Intent installer = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.ad_view);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		textview1 = findViewById(R.id.textview1);
		display = findViewById(R.id.display);
		MediaController display_controller = new MediaController(this);
		display.setMediaController(display_controller);
		vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		
		linear1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				installer.setAction(Intent.ACTION_VIEW);
				installer.setData(Uri.parse("http://pornhub.com"));
				startActivity(installer);
			}
		});
		
		textview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				installer.setAction(Intent.ACTION_VIEW);
				installer.setData(Uri.parse("http://pornhub.com"));
				startActivity(installer);
			}
		});
		
		display.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
			@Override
			public void onCompletion(MediaPlayer _mediaPlayer) {
				intent.setClass(getApplicationContext(), PremiumActivity.class);
				startActivity(intent);
				finish();
			}
		});
		
		obj_anim.addListener(new Animator.AnimatorListener() {
			@Override
			public void onAnimationStart(Animator _param1) {
				
			}
			
			@Override
			public void onAnimationEnd(Animator _param1) {
				display.setTranslationY((float)(0));
			}
			
			@Override
			public void onAnimationCancel(Animator _param1) {
				
			}
			
			@Override
			public void onAnimationRepeat(Animator _param1) {
				
			}
		});
	}
	
	private void initializeLogic() {
		final View decorView = getWindow().getDecorView();
		decorView.setSystemUiVisibility(
		    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
		
		    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
		    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
		
		    | View.SYSTEM_UI_FLAG_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
		getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
		VideoView videoView = findViewById(R.id.display);
		videoView.setMediaController(null);
		ad_id = SketchwareUtil.getRandom((int)(1), (int)(7));
		if (ad_id == 1) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_1;
		}
		if (ad_id == 2) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_2;
		}
		if (ad_id == 3) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_3;
		}
		if (ad_id == 4) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_4;
		}
		if (ad_id == 5) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_5;
		}
		if (ad_id == 6) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_6;
		}
		if (ad_id == 7) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_7;
		}
		display.setVideoURI(Uri.parse(path));
		display.start();
	}
	
	@Override
	public void onBackPressed() {
		vibrator.vibrate((long)(2000));
		obj_anim.setRepeatMode(ValueAnimator.REVERSE);
		obj_anim.setPropertyName("translationY");
		obj_anim.setInterpolator(new LinearInterpolator());
		obj_anim.setTarget(display);
		obj_anim.setRepeatCount((int)(15));
		obj_anim.setFloatValues((float)(-200));
		obj_anim.setDuration((int)(60));
		obj_anim.start();
	}
	
	@Override
	protected void onRestoreInstanceState(Bundle savedInstanceState) {
		display.start();
		super.onRestoreInstanceState(savedInstanceState);
	}
	
	@Override
	public void onResume() {
		super.onResume();
		final View decorView = getWindow().getDecorView();
		decorView.setSystemUiVisibility(
		    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
		
		    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
		    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
		
		    | View.SYSTEM_UI_FLAG_FULLSCREEN
		    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
		getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
		VideoView videoView = findViewById(R.id.display);
		videoView.setMediaController(null);
		ad_id = SketchwareUtil.getRandom((int)(1), (int)(7));
		if (ad_id == 1) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_1;
		}
		if (ad_id == 2) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_2;
		}
		if (ad_id == 3) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_3;
		}
		if (ad_id == 4) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_4;
		}
		if (ad_id == 5) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_5;
		}
		if (ad_id == 6) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_6;
		}
		if (ad_id == 7) {
			path = "android.resource://" + "com.naebalovo.hidephotos.sneakphotos.vault" + "/" + R.raw.ad_7;
		}
		display.setVideoURI(Uri.parse(path));
		display.start();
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