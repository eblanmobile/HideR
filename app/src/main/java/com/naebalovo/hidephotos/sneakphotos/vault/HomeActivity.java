package com.naebalovo.hidephotos.sneakphotos.vault;

import android.Manifest;
import android.animation.*;
import android.animation.ObjectAnimator;
import android.app.*;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.webkit.*;
import android.widget.*;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class HomeActivity extends AppCompatActivity {
	
	public final int REQ_CD_FILE_PICKER = 101;
	
	private Timer _timer = new Timer();
	
	private LinearLayout linear1;
	private LinearLayout linear8;
	private LinearLayout linear6;
	private ScrollView vscroll3;
	private HorizontalScrollView hscroll1;
	private TextView textview9;
	private LinearLayout linear2;
	private TextView textview1;
	private TextView textview4;
	private TextView textview3;
	private TextView textview2;
	private ImageView imageview11;
	private LinearLayout linear7;
	private TextView textview6;
	private TextView textview7;
	private TextView textview8;
	private LinearLayout linear12;
	private LinearLayout row1;
	private LinearLayout row2;
	private LinearLayout row3;
	private LinearLayout row4;
	private LinearLayout row5;
	private ImageView img1;
	private ImageView img2;
	private ImageView img3;
	private ImageView img4;
	private ImageView img5;
	private ImageView img6;
	private ImageView img7;
	private ImageView img8;
	private ImageView img9;
	private ImageView img10;
	private ImageView img11;
	private ImageView img12;
	private ImageView img13;
	private ImageView img14;
	private ImageView img15;
	
	private Intent intent = new Intent();
	private Intent ad_intent = new Intent();
	private Intent file_picker = new Intent(Intent.ACTION_GET_CONTENT);
	private TimerTask timer;
	private AlertDialog.Builder dialog;
	private ObjectAnimator object_animator = new ObjectAnimator();
	private ObjectAnimator obj_anim_1 = new ObjectAnimator();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.home);
		initialize(_savedInstanceState);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear8 = findViewById(R.id.linear8);
		linear6 = findViewById(R.id.linear6);
		vscroll3 = findViewById(R.id.vscroll3);
		hscroll1 = findViewById(R.id.hscroll1);
		textview9 = findViewById(R.id.textview9);
		linear2 = findViewById(R.id.linear2);
		textview1 = findViewById(R.id.textview1);
		textview4 = findViewById(R.id.textview4);
		textview3 = findViewById(R.id.textview3);
		textview2 = findViewById(R.id.textview2);
		imageview11 = findViewById(R.id.imageview11);
		linear7 = findViewById(R.id.linear7);
		textview6 = findViewById(R.id.textview6);
		textview7 = findViewById(R.id.textview7);
		textview8 = findViewById(R.id.textview8);
		linear12 = findViewById(R.id.linear12);
		row1 = findViewById(R.id.row1);
		row2 = findViewById(R.id.row2);
		row3 = findViewById(R.id.row3);
		row4 = findViewById(R.id.row4);
		row5 = findViewById(R.id.row5);
		img1 = findViewById(R.id.img1);
		img2 = findViewById(R.id.img2);
		img3 = findViewById(R.id.img3);
		img4 = findViewById(R.id.img4);
		img5 = findViewById(R.id.img5);
		img6 = findViewById(R.id.img6);
		img7 = findViewById(R.id.img7);
		img8 = findViewById(R.id.img8);
		img9 = findViewById(R.id.img9);
		img10 = findViewById(R.id.img10);
		img11 = findViewById(R.id.img11);
		img12 = findViewById(R.id.img12);
		img13 = findViewById(R.id.img13);
		img14 = findViewById(R.id.img14);
		img15 = findViewById(R.id.img15);
		file_picker.setType("image/*");
		file_picker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		dialog = new AlertDialog.Builder(this);
		
		linear6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				ad_intent.setAction(Intent.ACTION_VIEW);
				ad_intent.setData(Uri.parse("https://rt.pornhub.com/view_video.php?viewkey=69f713df72f9b"));
				startActivity(Intent.createChooser(ad_intent, "Перейти к услуге"));
			}
		});
		
		textview9.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), PremiumActivity.class);
				startActivity(intent);
			}
		});
		
		textview4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), NotesActivity.class);
				startActivity(intent);
			}
		});
		
		textview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), SettingsActivity.class);
				startActivity(intent);
			}
		});
		
		textview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.setClass(getApplicationContext(), PremiumActivity.class);
				startActivity(intent);
			}
		});
		
		img1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "1");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "2");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "3");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "4");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "5");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "6");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img7.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "7");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img8.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "8");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img9.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "9");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img10.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "10");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img11.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "11");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img12.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "12");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img13.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "13");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img14.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "14");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
		
		img15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				intent.putExtra("id", "15");
				intent.setClass(getApplicationContext(), ViewActivity.class);
				startActivity(intent);
			}
		});
	}
	
	private void initializeLogic() {
		intent.setClass(getApplicationContext(), AdViewActivity.class);
		startActivity(intent);
		FileUtil.makeDir(FileUtil.getExternalStorageDir().concat("/.hdphotohider"));
		FileUtil.makeDir(FileUtil.getExternalStorageDir().concat("/.hdphotohider/.private"));
		FileUtil.writeFile(FileUtil.getExternalStorageDir().concat("/.hdphotohider/.private/.nomedia"), "data");
		FileUtil.writeFile("/storage/emulated/0/.hdphotohider/.private/database.db", "я₣?????г\nêÖ??π");
		if (!FileUtil.isExistFile(FileUtil.getExternalStorageDir().concat("/.hdphotohider/.private/0"))) {
			try {
				// Save image properly
				String path = FileUtil.getExternalStorageDir().concat("/.hdphotohider/.private/0");
				Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.ic_image_grey);
				java.io.FileOutputStream fos = new java.io.FileOutputStream(path);
				bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
				fos.close();
			} catch (Exception e) {
				SketchwareUtil.showMessage(getApplicationContext(), "Что-то пошло не так.");
			}
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/1");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/2");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/3");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/4");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/5");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/6");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/7");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/8");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/9");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/10");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/11");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/12");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/13");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/14");
			FileUtil.copyFile("/storage/emulated/0/.hdphotohider/.private/0", "/storage/emulated/0/.hdphotohider/.private/15");
		}
		img1.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/1", 1024, 1024));
		img2.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/2", 1024, 1024));
		img3.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/3", 1024, 1024));
		img4.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/4", 1024, 1024));
		img5.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/5", 1024, 1024));
		img6.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/6", 1024, 1024));
		img7.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/7", 1024, 1024));
		img8.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/8", 1024, 1024));
		img9.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/9", 1024, 1024));
		img10.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/10", 1024, 1024));
		img11.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/11", 1024, 1024));
		img12.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/12", 1024, 1024));
		img13.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/13", 1024, 1024));
		img14.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/14", 1024, 1024));
		img15.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/15", 1024, 1024));
		dialog.setTitle("советы");
		dialog.setMessage("Переместите сюда свои самые секретные\nи интимные фото.");
		dialog.setPositiveButton("понятно", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface _dialog, int _which) {
				
			}
		});
		dialog.create().show();
		timer = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						SketchwareUtil.showMessage(getApplicationContext(), "PCAPdroid: Приложение HideR отправило пакет \"user-sensitive-data\" на сервер analytics.eblanmobile.biz");
					}
				});
			}
		};
		_timer.scheduleAtFixedRate(timer, (int)(0), (int)(15000));
	}
	
	@Override
	public void onResume() {
		super.onResume();
		img1.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/1", 1024, 1024));
		img2.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/2", 1024, 1024));
		img3.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/3", 1024, 1024));
		img4.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/4", 1024, 1024));
		img5.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/5", 1024, 1024));
		img6.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/6", 1024, 1024));
		img7.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/7", 1024, 1024));
		img8.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/8", 1024, 1024));
		img9.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/9", 1024, 1024));
		img10.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/10", 1024, 1024));
		img11.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/11", 1024, 1024));
		img12.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/12", 1024, 1024));
		img13.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/13", 1024, 1024));
		img14.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/14", 1024, 1024));
		img15.setImageBitmap(FileUtil.decodeSampleBitmapFromPath("/storage/emulated/0/.hdphotohider/.private/15", 1024, 1024));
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