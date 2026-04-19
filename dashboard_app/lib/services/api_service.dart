import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/dashboard_data.dart';

class ApiService {
static const String baseUrl = 'http://localhost:8080/api/dashboard';
  // Android emulator: 10.0.2.2
  // Windows desktop/web: use http://localhost:8080/api/dashboard

  Future<List<DashboardData>> fetchAll() async {
    final response = await http.get(Uri.parse(baseUrl));

    if (response.statusCode == 200) {
      final List data = jsonDecode(response.body);
      return data.map((e) => DashboardData.fromJson(e)).toList();
    } else {
      throw Exception('Failed to load data');
    }
  }
}